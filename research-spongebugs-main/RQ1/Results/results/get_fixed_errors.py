import csv


input_csv_path = 'before_csv.csv'
after_csv_path = 'after_csv.csv'
output_csv_path = 'fixed_errors.csv'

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

        try:
            with open(after_csv_path, newline='', encoding='utf-8') as after_file:
                after_reader = csv.DictReader(after_file)
                status = "NOT FOUND"
                for after_row in after_reader:
                    if (after_row['filename'] == filename and after_row['startLine'] == str(start_line) and
                    after_row['rule'] == rule and after_row['endLine'] == str(end_line)):
                            status = "FOUND"
                            break
                if status == "FOUND":
                    continue
            writer.writerow(row)

        except Exception as e:
            print(f"Error processing {filename}: {e}")
