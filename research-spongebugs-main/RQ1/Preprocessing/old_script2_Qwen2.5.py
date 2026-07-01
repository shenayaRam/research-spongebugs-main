import json
import os
# from transformers import pipeline
import requests
from tqdm import tqdm

# =========================
# CONFIG
# =========================
# A list of file names (or file paths) you want to process.
FILE_LIST = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\N-Files\new_files.txt"
# A cleaned SonarQube issues file (JSON).
ISSUE_FILE = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\N-Files\issues_clean.json"
# The actual Java source code folder (2593 files)
#CODE_DIR = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\src\main\java\com\spongebugs"
# Where your script saves results.
#OUTPUT_DIR = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\fixed_code"
# Point CODE_DIR at whichever folder actually contains your .java files.
# The script will print a warning at startup if the folder is empty or missing.
CODE_DIR   = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\src\main\java\com\spongebugs2"
OUTPUT_DIR = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\test_fixedCode"
FAILED_LOG = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\failed_files.txt"
MAX_ISSUES = 5                      # SelectIssue: 3–5 per prompt

os.makedirs(OUTPUT_DIR, exist_ok=True)


def call_ollama(prompt):
    response = requests.post(
        "http://localhost:11434/api/generate",
        json={
            "model": "qwen2.5-coder:0.5b",  # or whatever model you pulled in ollama
            "prompt": prompt,
            "stream": False
        }
    )
    return response.json()["response"].strip()


# =========================
# SEVERITY RANKING (lower = higher priority)
# =========================
SEVERITY_RANK = {
    "blocker":  0,
    "critical": 1,
    "major":    2,
    "minor":    3,
    "info":     4
}

# =========================
# LOAD HELPERS
# =========================


def load_json(path):
    with open(path, "r", encoding="utf-8") as f:
        return json.load(f)


def load_code(file_path):
    with open(file_path, "r", encoding="utf-8") as f:
        return f.readlines()


def load_file_list(path):
    with open(path, "r", encoding="utf-8") as f:
        return {line.strip() for line in f if line.strip()}

# =========================
# SELECT TOP ISSUES BY SEVERITY
# =========================


def select_top_issues(issues):
    return sorted(
        issues,
        key=lambda x: SEVERITY_RANK.get(x.get("severity", "info").lower(), 99)
    )[:MAX_ISSUES]

# =========================
# BUILD SELECTISSUE-STYLE PROMPT
#
# Issues are injected inline at the exact line where they occur,
# matching the SelectIssue method from the paper.
# =========================


def build_prompt(code_lines, top_issues):
    # Map 1-based line number -> issue
    issue_at_line = {}
    for issue in top_issues:
        ln = issue.get("line")
        if ln is not None:
            issue_at_line[ln] = issue

    tagged_lines = []
    for i, line in enumerate(code_lines, start=1):
        if i in issue_at_line:
            issue = issue_at_line[i]
            desc = f"{issue['message']} ({issue['type']}, {issue['severity']})"
            tagged_lines.append(f"// {desc} // <start issue>\n")
            tagged_lines.append(line)
            tagged_lines.append("// <end issue>\n")
        else:
            tagged_lines.append(line)

    tagged_code = "".join(tagged_lines)

    return f"""You are asked to fix the following Java code.

The following code has issues highlighted in the form:
// <issue description> // <start issue>
<code>
// <end issue>

You may edit any part of the code to fix these issues.
Respond with the whole solution only. No markdown. No explanations.

INPUT CODE WITH ISSUES:
{tagged_code}
"""
# =========================
# EXTRACT GENERATED CODE
# (strip the prompt prefix from the model output)
# =========================

# =========================
# MAIN PIPELINE
# =========================


def clean_java_output(text):
    text = text.replace("```java", "").replace("```", "")

    lines = text.split("\n")
    cleaned = [
        line for line in lines
        if "// <start issue>" not in line
        and "// <end issue>" not in line
        and "// CODE_SMELL" not in line
    ]

    return "\n".join(cleaned).strip()

def main():
    records = load_json(ISSUE_FILE)
    filenames = load_file_list(FILE_LIST)  # set of bare filenames

    failed = []
    processed = 0

    # e.g. "new-java-project-for-7829:Foo.java"
    for record in tqdm(records, desc="Processing files"):
        file_key = record.get("file", "")
        issues = record.get("issues", [])

        # Extract bare filename from "project:filename" format
        basename = file_key.split(":")[-1] if ":" in file_key else file_key

        # Only process files that appear in new_files.txt
        if basename not in filenames:
            continue

        file_path = os.path.join(CODE_DIR, basename)

        if not os.path.exists(file_path):
            print(f"Skipping (file not on disk): {basename}")
            continue

        # Skip if already fixed
        out_path = os.path.join(OUTPUT_DIR, basename)
        if os.path.exists(out_path):
            print(f"Already done: {basename}")
            continue

        if not issues:
            continue

        top_issues = select_top_issues(issues)
        code_lines = load_code(file_path)
        prompt = build_prompt(code_lines, top_issues)

        try:
            fixed_code = call_ollama(prompt)

            fixed_code = clean_java_output(fixed_code)

            with open(out_path, "w", encoding="utf-8") as f:
                f.write(fixed_code)

            processed += 1
            print(f"[{processed}] Fixed: {basename}")

        except Exception as e:
            print(f"Failed: {basename} -> {e}")
            failed.append(file_key)

    if failed:
        with open(FAILED_LOG, "w", encoding="utf-8") as f:
            f.write("\n".join(failed))
        print(f"\n{len(failed)} files failed — see {FAILED_LOG}")

    print(f"\nDone. {processed} files fixed.")


if __name__ == "__main__":
    main()
