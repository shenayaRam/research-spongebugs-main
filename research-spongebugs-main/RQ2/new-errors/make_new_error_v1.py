import csv
import os

def read_lines_from_file(filepath, start_line, end_line):
    """Read lines from a file between start_line and end_line (1-based index)."""
    with open(filepath, 'r', encoding='utf-8') as file:
        lines = file.readlines()
        return ''.join(lines[start_line - 1:end_line]).strip()

def check_code_fragment_in_other_file(fragment, filepath):
    """Check if the code fragment exists in the given file."""
    with open(filepath, 'r', encoding='utf-8') as file:
        content = file.read()
        return fragment in content


input_csv_path = 'after_csv_errors_v1.csv'
before_csv_path = 'before_csv_errors_v1.csv'
output_csv_path = 'new_errors_only_v1.csv'

with open(input_csv_path, newline='', encoding='utf-8') as infile, \
     open(output_csv_path, 'w', newline='', encoding='utf-8') as outfile:

    reader = csv.DictReader(infile)
    fieldnames = reader.fieldnames
    writer = csv.DictWriter(outfile, fieldnames=fieldnames)
    writer.writeheader()

    for row in reader:
        filename = row['filename']
        start_line = int(row['startLine'])
        end_line = int(row['endLine'])
        rule = row['rule']

        spongebugs_after = os.path.join('spongebugs_after', filename)
        spongebugs_before = os.path.join('spongebugs_before', filename)

        if not os.path.exists(spongebugs_after):
            print(f"File missing in spongebugs_after: {spongebugs_after}")
            continue
        if not os.path.exists(spongebugs_before):
            print(f"File missing in spongebugs_before: {spongebugs_before}")
            continue

        try:
            fragment = read_lines_from_file(spongebugs_after, start_line, end_line)
            exists = check_code_fragment_in_other_file(fragment, spongebugs_before)

            if exists:
                continue
            
            with open(before_csv_path, newline='', encoding='utf-8') as before_file:
                before_reader = csv.DictReader(before_file)
                status = "NOT FOUND"
                for before_row in before_reader:
                    if (before_row['filename'] == filename and before_row['startLine'] == str(start_line) and
                    before_row['rule'] == rule and before_row['endLine'] == str(end_line)):
                            status = "FOUND"
                            break
                if status == "FOUND":
                    continue
            
            writer.writerow(row)

        except Exception as e:
            print(f"Error processing {filename}: {e}")
