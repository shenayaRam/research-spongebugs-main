# This script reads a JSON file containing issues, extracts relevant information, 
# and writes it to a CSV file.
from collections import defaultdict
import csv
import json

# Load JSON file
with open("before_spongebugs.json", "r") as file:
    issues = json.load(file)
    print(f"Loaded {len(issues)} issues from before_issues_1.json")

print(f"Total issues loaded: {len(issues)}")

csv_file = "before_csv.csv"
fields = ["filename", "rule", "line", "startLine", "endLine", "startOffset", "endOffset"]

with open(csv_file, mode="w", newline="") as file:
    writer = csv.writer(file)
    writer.writerow(fields)  # Write headers

    for entry in issues:
        filename = entry["component"].split(":")[-1].split("/")[-1]
        rule = entry["rule"].split(":")[-1]  # Extract rule after "java:"
        if "line" not in entry:  # Skip entries without line number
            continue

        # Defaulting to empty or zero if values are missing
        line = entry.get("line", "")
        text_range = entry.get("textRange", {})
        startLine = text_range.get("startLine", "")
        endLine = text_range.get("endLine", "")
        startOffset = text_range.get("startOffset", "")
        endOffset = text_range.get("endOffset", "")

        writer.writerow([filename, rule, line, startLine, endLine, startOffset, endOffset])

print(f"CSV file '{csv_file}' created successfully.")