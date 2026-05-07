import json
from collections import defaultdict

INPUT_FILE = "before_rq2.json"          # your raw SonarQube export
OUTPUT_FILE = "issues_clean.json"   # output for LLM

def simplify_issue(issue):
    """
    Keep only LLM-relevant fields.
    """
    return {
        "line": issue.get("line"),
        "severity": issue.get("severity", "").lower(),
        "type": issue.get("type"),
        "message": issue.get("message")
    }

def load_json(path):
    with open(path, "r", encoding="utf-8") as f:
        return json.load(f)

def save_json(data, path):
    with open(path, "w", encoding="utf-8") as f:
        json.dump(data, f, indent=2)

def group_by_file(issues):
    grouped = defaultdict(list)

    for issue in issues:
        file_path = issue.get("component", "unknown_file")

        cleaned = simplify_issue(issue)

        # skip broken entries
        if cleaned["line"] is None or cleaned["message"] is None:
            continue

        grouped[file_path].append(cleaned)

    return grouped

def main():
    raw_data = load_json(INPUT_FILE)

    # if your JSON is a single object or list
    if isinstance(raw_data, dict):
        raw_data = [raw_data]

    cleaned = group_by_file(raw_data)

    output = []

    for file_path, issues in cleaned.items():
        output.append({
            "file": file_path,
            "issues": issues[:5]  # 🔥 limit to top 5 issues (important for LLM)
        })

    save_json(output, OUTPUT_FILE)

    print(f"Done. Clean dataset saved to {OUTPUT_FILE}")

if __name__ == "__main__":
    main()