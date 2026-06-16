# This script tests the end-to-end process of selecting the top 5 most severe issues from SonarQube,
# building a prompt for Ollama, and saving the fixed code.
# another file that was used for qwen testing


import json
import os
import requests

# =========================
# CONFIGURATION
# =========================

ISSUE_FILE = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\N-Files\issues_clean.json"

CODE_DIR = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\src\main\java\com\spongebugs"

OUTPUT_DIR = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\fixed_code"

os.makedirs(OUTPUT_DIR, exist_ok=True)

print("ISSUE_FILE exists:", os.path.exists(ISSUE_FILE))
print("CODE_DIR exists:", os.path.exists(CODE_DIR))


# =========================
# SEVERITY ORDER
# =========================

SEVERITY_RANK = {
    "blocker": 0,
    "critical": 1,
    "major": 2,
    "minor": 3,
    "info": 4
}


# =========================
# HELPER FUNCTIONS
# =========================

def load_json(path):
    with open(path, "r", encoding="utf-8") as f:
        return json.load(f)


def load_code(file_path):
    with open(file_path, "r", encoding="utf-8") as f:
        return f.readlines()


def select_top_issues(issues):
    return sorted(
        issues,
        key=lambda x: SEVERITY_RANK.get(x.get("severity", "info").lower(), 99)
    )[:5]


def build_prompt(code_lines, top_issues):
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

            tagged_lines.append(f"// {desc}\n")
            tagged_lines.append("// <start issue>\n")
            tagged_lines.append(line)
            tagged_lines.append("// <end issue>\n")
        else:
            tagged_lines.append(line)

    tagged_code = "".join(tagged_lines)

    return f"""You are a Java code repair tool.

RULES:
- Output ONLY valid Java code
- Do NOT include explanations
- Do NOT include markdown
- Do NOT include comments outside Java code

Fix the issues in this code:

{tagged_code}
"""


def call_ollama(prompt):
    response = requests.post(
        "http://localhost:11434/api/generate",
        json={
            "model": "qwen2.5-coder:0.5b",
            "prompt": prompt,
            "stream": False
        }
    )

    return response.json()["response"].strip()


# =========================
# MAIN LOOP
# =========================

records = load_json(ISSUE_FILE)
count = 0

for record in records:

    if count >= 2:
        break

    file_key = record.get("file", "")
    issues = record.get("issues", [])

    basename = file_key.split(":")[-1].replace("/", os.sep)

    file_path = os.path.join(CODE_DIR, basename)

    if not os.path.exists(file_path):
        print(f"Skipping (not on disk): {basename}")
        continue

    top_issues = select_top_issues(issues)
    code_lines = load_code(file_path)
    prompt = build_prompt(code_lines, top_issues)

    print(f"Processing: {basename}")

    fixed_code = call_ollama(prompt)

    # 🚨 Safety cleanup (prevents broken files)
    if "```" in fixed_code:
        fixed_code = fixed_code.replace("```java", "").replace("```", "")

    out_path = os.path.join(OUTPUT_DIR, os.path.basename(basename))

    with open(out_path, "w", encoding="utf-8") as f:
        f.write(fixed_code)

    print(f"Fixed: {basename}")
    print("--- Preview ---")
    print(fixed_code[:300])
    print("---")

    count += 1