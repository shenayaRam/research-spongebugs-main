import json
import os
import requests
from tqdm import tqdm

# =========================
# CONFIG
# =========================
ISSUE_FILE = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\N-Files\CleanedSonarQubeExtract.json"
CODE_DIR = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\src\main\java\com\sponspongebugs_6Files(raw files)gebugs2"
OUTPUT_DIR = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\test_fixedCode"

API_URL = "https://llm.uod.otago.ac.nz/v1/chat/completions"
API_KEY = os.environ.get("OTAGO_LLM_API_KEY", "sk-y4hUBYJOEtXZVBDqbjbeGQ")
MODEL = "Kimi-K2.5"  # or your preferred model

HEADERS = {
    "Content-Type": "application/json",
    "Authorization": f"Bearer {API_KEY}"
}

MAX_FILES = 6  # Set to None to process all

TEMPERATURE = 0.2
TOP_P = 0.75
FREQUENCY_PENALTY = 0.0
PRESENCE_PENALTY = 0.0

os.makedirs(OUTPUT_DIR, exist_ok=True)


# =========================
# LLM CALL
# =========================
def call_llm(prompt: str) -> str:
    payload = {
        "model": MODEL,
        "messages": [
            {
                "role": "system",
                "content": (
                    "You are a Java static analysis repair engine. "
                    "Fix ALL flagged issues and return ONLY the fixed Java code. "
                    "No markdown, no explanations, no backticks."
                )
            },
            {"role": "user", "content": prompt}
        ],
        "temperature":       TEMPERATURE,
        "top_p":             TOP_P,
        "frequency_penalty": FREQUENCY_PENALTY,
        "presence_penalty":  PRESENCE_PENALTY,
        "max_tokens":        4096,
        "stream":            False
    }
    r = requests.post(API_URL, json=payload, headers=HEADERS, timeout=120)
    r.raise_for_status()
    return r.json()["choices"][0]["message"]["content"].strip()


# =========================
# PROMPT BUILDER
# =========================
def build_prompt(code_lines, issues):
    by_line = {}
    for issue in issues:
        ln = issue.get("line")
        if ln:
            by_line.setdefault(ln, []).append(issue)

    tagged = []
    for i, line in enumerate(code_lines, start=1):
        if i in by_line:
            for issue in by_line[i]:
                tagged.append(
                    f"// FIX [{issue['rule']}] {issue['type']} - {issue['message']}\n"
                )
            tagged.append("// <start issue>\n")
            tagged.append(line)
            tagged.append("// <end issue>\n")
        else:
            tagged.append(line)

    return (
        "Fix ALL flagged issues in this Java code.\n"
        "Return ONLY the complete fixed Java source code.\n"
        "No markdown, no explanations, no backticks.\n\n"
        + "".join(tagged)
    )


# =========================
# CLEAN LLM OUTPUT
# =========================
def clean(text):
    text = text.replace("```java", "").replace("```", "")
    return "\n".join(
        line for line in text.split("\n")
        if "// <start issue>" not in line
        and "// <end issue>" not in line
    ).strip()


# =========================
# MAIN
# =========================
def main():

    print("Testing fixing LLM call...")

    with open(ISSUE_FILE, "r", encoding="utf-8") as f:
        records = json.load(f)

    print(f"[INFO] Records in JSON: {len(records)}")
    if MAX_FILES:
        print(f"[INFO] Test mode: stopping after {MAX_FILES} file(s)\n")

    done, failed = 0, []

    for record in tqdm(records, desc="Fixing"):
        if MAX_FILES and done >= MAX_FILES:
            print(f"\n[INFO] Reached MAX_FILES={MAX_FILES}. Stopping.")
            break

        file_key = record.get("file", "")
        issues = record.get("issues", [])

        # Strip "project:filename" prefix
        name = file_key.split(":")[-1]

        if not name.endswith(".java"):
            continue

        if not issues:
            print(f"[SKIP] No issues: {name}")
            continue

        in_path = os.path.join(CODE_DIR, name)
        out_path = os.path.join(OUTPUT_DIR, name)

        if not os.path.exists(in_path):
            print(f"[SKIP] Not on disk: {name}")
            continue

        if os.path.exists(out_path):
            print(f"[SKIP] Already fixed: {name}")
            continue

        try:
            with open(in_path, "r", encoding="utf-8") as f:
                code = f.readlines()

            prompt = build_prompt(code, issues)
            print("[DEBUG] Prompt built, calling LLM...", prompt)
            fixed = clean(call_llm(prompt))

            with open(out_path, "w", encoding="utf-8") as f:
                f.write(fixed)

            done += 1
            print(f"[OK] {name} ({len(issues)} issue(s))")

        except Exception as e:
            print(f"[FAIL] {name}: {e}")
            failed.append(name)

    if failed:
        print(f"\nFailed ({len(failed)}): {failed}")

    print(f"\nDone — fixed {done} file(s)")


if __name__ == "__main__":
    main()
