import json
import os
import requests
from tqdm import tqdm

# =========================
# CONFIG
# =========================
# this file is the clean json file from SonarQube
ISSUE_FILE = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\N-Files\CleanedSonarQubeExtract.json"
# this folder has the 10 files for testing
CODE_DIR = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\src\main\java\com\spongebugs_10Files(raw files)"
OUTPUT_DIR = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\test_fixedCode"

API_URL = "https://llm.uod.otago.ac.nz/v1/chat/completions"
API_KEY = os.environ.get("OTAGO_LLM_API_KEY", "sk-ItLGoCy3xAYn7dTFoo_Xag")

# MODEL = "DeepSeek-V3.2" #so far best model for fixing code
# MODEL = "claude-opus-4-6" #didnt work
# MODEL = "Kimi-K2.5"
MODEL = "gpt-5.4"

HEADERS = {
    "Content-Type": "application/json",
    "Authorization": f"Bearer {API_KEY}"
}

MAX_FILES = 10  # set number for testing
# hyperparameters for LLM call
# Taken directly from research paper (Our results indicate that optimal performance is
# achieved with a temperature below 0.5, top probability below
# 0.75, frequency penalty above −1 and below 1.5, and presence
# penalty above −1. We make our dataset and results available to
# facilitate replication.)
TEMPERATURE = 0.1
TOP_P = 0.75

os.makedirs(OUTPUT_DIR, exist_ok=True)


# =========================
# LLM CALL (WITH RETRIES)
# =========================
def call_llm(prompt: str, retries=2) -> str:
    # sends a prompt to the LLM API and returns the model's response as a string.
    # If the request fails, it will retry up to `retries` times before giving up

    # Build the request body (payload) with the model settings and our prompt
    payload = {
        "model": MODEL,
        "messages": [
            {
                # System message tells the LLM what role it plays
                "role": "system",
                "content": (
                    "You are a Java automated program repair system. "
                    "Fix SonarQube issues and return ONLY the full corrected Java file. "
                    "No explanations, no markdown."
                )
            },
            {"role": "user", "content": prompt}
        ],
        "temperature": TEMPERATURE,
        "top_p": TOP_P,
        # MAX_TOKENS controls the maximum length of the LLM's response (the fixed Java file).
        # This value was chosen after looking at the token counts of all files in the dataset
        # (2,592 files). The average file had 121 tokens, the median was 71, and the
        # largest file had 3,476 tokens.
        #
        # When fixing code, the LLM usually only makes small changes, so the output is not
        # expected to be much larger than the original file. To be safe, the maximum token
        # limit was set to 7,000, which is more than double the size of the largest file.
        # This provides enough space for the model to return complete fixes without the
        # response being cut off.
        "max_tokens": 7000,
        "stream": False  # We want the full response at once, not streamed in parts
    }

    # Try sending the request — retry if something goes wrong
    for attempt in range(retries + 1):
        try:
            # Send POST request to the LLM API with a 5-minute timeout
            r = requests.post(API_URL, json=payload,
                              headers=HEADERS, timeout=300)
            # If the API returned an error status code, print it and try again
            if not r.ok:
                print(f"[API ERROR] {r.status_code} -> {r.text}")
                continue

            data = r.json()
            choice = data["choices"][0]
            finish_reason = choice.get("finish_reason", "unknown")
            text = choice["message"]["content"].strip()

            # Warn if the model ran out of tokens before finishing
            if finish_reason == "length":
                print(
                    f"[WARN] Hit token limit for this file, output may be truncated")
            # If we got a non-empty response, return it
            if text:
                return text

        except Exception as e:
            # Catch any unexpected errors (network issues, bad JSON, etc.)
            print(f"[REQUEST ERROR] {e}")
        # Print retry message if there are attempts remaining
        if attempt < retries:
            print(f"[RETRY] attempt {attempt + 1}/{retries + 1}")
    # If all attempts failed, return an empty string
    return ""


# =========================
# PROMPT BUILDER
# =========================
def build_prompt(code_lines, issues):

    # Takes the original Java code and its list of SonarQube issues,
    # then inserts inline comment annotations above each problematic line.
    # This gives the LLM clear context about what needs to be fixed and where.

    # Group issues by their line number for easy lookup
    by_line = {}

    for issue in issues:
        ln = issue.get("line")
        if ln:
            by_line.setdefault(ln, []).append(issue)

    # Build the annotated version of the code line by line
    tagged = []

    for i, line in enumerate(code_lines, start=1):
        if i in by_line:
            # If this line has issues, insert comment annotations above it
            for issue in by_line[i]:
                tagged.append(
                    f"// RULE: {issue.get('rule')}\n"
                    f"// TYPE: {issue.get('type')}\n"
                    f"// MESSAGE: {issue.get('message')}\n"
                )
# Taken from the static analysis as a feedback loop research paper
# Specific Tagging Format: To ensure the LLM (GPT-4o) knew exactly
# which lines of code to fix, they came up with a structured tagging format:
# <description> <start issue> <code> <end issue>
# This method "injected" the problem description directly at the
# corresponding line in the code snippet
            # Marker so the LLM knows the issue starts here
            tagged.append("// <start issue>\n")
            tagged.append(line)                  # The actual problematic line
            # Marker so the LLM knows the issue ends here
            tagged.append("// <end issue>\n")
        else:
            tagged.append(line)

# Combine everything into the final prompt string
    return (
        "Fix ALL SonarQube issues in this Java file.\n"
        "Return ONLY the full corrected Java source code.\n"
        "No explanations, no markdown.\n\n"
        + "".join(tagged)
    )


# =========================
# CLEAN OUTPUT
# =========================

def clean(text):
    # Removes markdown code fences (```java ... ```) if the LLM accidentally
    # wraps its response in them, despite being told not to.
    lines = text.splitlines()

    # Remove the opening fence (e.g. ```java or ```) if present
    if lines and lines[0].strip().startswith("```"):
        lines = lines[1:]
    # Remove the closing fence if present
    if lines and lines[-1].strip() == "```":
        lines = lines[:-1]
    return "\n".join(lines).strip()


# =========================
# MAIN PIPELINE
# =========================
def main():

    # The main entry point. Loops through all Java files that have SonarQube issues,
    # sends each one to the LLM for repair, and saves the fixed version to disk.

    print("Starting LLM-based SonarQube repair pipeline...")
    # Load the SonarQube issue data from the JSON file
    with open(ISSUE_FILE, "r", encoding="utf-8") as f:
        records = json.load(f)

    print(f"[INFO] Loaded {len(records)} files")

    done = 0  # Counter for how many files fixed
    # List to track files that couldn't be fixed (for later analysis)
    failed = []

    # Loop through each file record in the JSON
    for record in tqdm(records, desc="Repairing files"):
        # Stop early if we've hit the max file limit
        if MAX_FILES and done >= MAX_FILES:
            break
        # Extract the file path and issue list from the record
        file_key = record.get("file", "")
        issues = record.get("issues", [])
        # Get just the filename
        name = file_key.split(":")[-1]

        # Skip if it's not a Java file
        if not name.endswith(".java"):
            continue

        # Skip if there are no issues to fix
        if not issues:
            continue

        # Build full paths for the input (original) and output (fixed) files
        in_path = os.path.join(CODE_DIR, name)
        out_path = os.path.join(OUTPUT_DIR, name)

        # Skip if we've already fixed this file in a previous run
        if os.path.exists(out_path):
            continue

        # Skip if the source file doesn't exist in our code directory
        if not os.path.exists(in_path):
            print(f"[SKIP] Missing file: {name}")
            continue

        try:
            # Read the original Java source code
            with open(in_path, "r", encoding="utf-8") as f:
                code_lines = f.readlines()

            # Build the annotated prompt for the LLM
            prompt = build_prompt(code_lines, issues)
            print("Prompt preview:")
            print(prompt)

            print(
                f"[INFO] {name} | issues={len(issues)} | prompt={len(prompt)} chars")
            # Send the prompt to the LLM and clean up the response
            fixed = clean(call_llm(prompt))

            # If the LLM returned nothing, try a simpler fallback prompt (no inline tags)
            if not fixed:
                simple_prompt = (
                    "Fix ALL SonarQube issues in this Java file and return ONLY the corrected Java source.\n"
                    "No explanations, no markdown.\n\n"
                    f"Issues to fix: {[i.get('message') for i in issues]}\n\n"
                    + "".join(code_lines)
                )
                print(f"[FALLBACK] Retrying {name} with simplified prompt")
                fixed = clean(call_llm(simple_prompt))
            # If still nothing, mark the file as failed and move on
            if not fixed:
                print(f"[FAIL] Empty output: {name}")
                failed.append(name)
                continue

            # Sanity check: warn if the output doesn't look like a valid Java file
            if "class " not in fixed and "interface " not in fixed and "enum " not in fixed:
                print(
                    f"[WARN] No class/interface/enum found in output: {name}")

            # Save the fixed Java file to the output directory
            with open(out_path, "w", encoding="utf-8") as f:
                f.write(fixed)

            done += 1
            print(f"[OK] {name}")

        except Exception as e:
            # Catch any unexpected errors during processing
            print(f"[ERROR] {name}: {e}")
            failed.append(name)

    # Print a summary of the run
    print("\n====================")
    print(f"Done: {done}")
    print(f"Failed: {len(failed)}")
    # Save the list of failed files to a JSON file for review
    if failed:
        with open("failed_files.json", "w") as f:
            json.dump(failed, f, indent=2)
        print("Failed list saved to failed_files.json")
    print("====================")


# Only run main() if this script is executed directly (not imported as a module)
if __name__ == "__main__":
    main()
