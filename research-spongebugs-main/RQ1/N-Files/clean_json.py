#file used to simplify the original JSON dataset, keeping only LLM-relevant fields and grouping by file path. 
#This is a preprocessing step before feeding the data into the LLM for fixing code issues.
import json
from collections import defaultdict

INPUT_FILE = "SonarQubeExtract.json"
OUTPUT_FILE = "CleanedSonarQubeExtract.json"

def simplify_issue(issue):
    """
    Keep only LLM-relevant fields.
    """
    return {
        "line": issue.get("line"),
        "type": issue.get("type"),
        "message": issue.get("message"),
        "rule": issue.get("rule"),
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

    if isinstance(raw_data, dict):
        raw_data = [raw_data]

    cleaned = group_by_file(raw_data)

    output = []

    for file_path, issues in cleaned.items():
        output.append({
            "file": file_path,
            "issues": issues   
        })

    save_json(output, OUTPUT_FILE)

    print(f"Done. Clean dataset saved to {OUTPUT_FILE}")

if __name__ == "__main__":
    main()