import csv

csv_file = "new_errors_only_v1.csv"
rules = set()

with open(csv_file, newline="", encoding="utf-8") as f:
    reader = csv.DictReader(f)
    for row in reader:
        rules.add(row["rule"])

for rule in sorted(rules):
    print(rule)
