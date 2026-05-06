import csv
import json

# Load JSON file
with open("before_rq2.json", "r", encoding="utf-8") as file:
    issues = json.load(file)

print(f"Loaded {len(issues)} issues from before_rq2.json")

fields = ["filename", "rule", "startLine", "endLine", "severity", "type"]

csv_v1 = "before_csv_errors_v1.csv"  # has startLine & endLine
csv_v2 = "before_csv_errors_v2.csv"  # missing startLine or endLine

with open(csv_v1, mode="w", newline="", encoding="utf-8") as file_v1, \
     open(csv_v2, mode="w", newline="", encoding="utf-8") as file_v2:

    writer_v1 = csv.writer(file_v1)
    writer_v2 = csv.writer(file_v2)

    writer_v1.writerow(fields)
    writer_v2.writerow(fields)

    for entry in issues:
        filename = entry.get("component", "").split(":")[-1].split("/")[-1]
        rule = entry.get("rule", "").split(":")[-1]
        severity = entry.get("severity", "")
        issue_type = entry.get("type", "")

        text_range = entry.get("textRange", {})
        startLine = text_range.get("startLine")
        endLine = text_range.get("endLine")

        row = [
            filename,
            rule,
            startLine if startLine is not None else "",
            endLine if endLine is not None else "",
            severity,
            issue_type
        ]

        # Separate based on presence of BOTH startLine and endLine
        if startLine is not None and endLine is not None:
            writer_v1.writerow(row)
        else:
            writer_v2.writerow(row)

print("CSV files created successfully:")
print(f" - {csv_v1} (issues with startLine and endLine)")
print(f" - {csv_v2} (issues missing startLine or endLine)")
