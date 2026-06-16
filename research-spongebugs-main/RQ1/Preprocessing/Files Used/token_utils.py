# This script counts the number of tokens in each Java file in the specified folder 
# and saves the results to a CSV file.

import os
import csv
import tiktoken

folder = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\src\main\java\com\spongebugs"
output_csv = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\token_counts.csv"

enc = tiktoken.get_encoding("cl100k_base")

with open(output_csv, "w", newline="", encoding="utf-8") as csvfile:
    writer = csv.writer(csvfile)
    writer.writerow(["File", "Token_Count"])

    for root, dirs, files in os.walk(folder):
        for file in files:
            if file.endswith(".java"):
                path = os.path.join(root, file)

                try:
                    with open(path, "r", encoding="utf-8") as f:
                        text = f.read()

                    token_count = len(enc.encode(text))
                    writer.writerow([file, token_count])

                    print(f"{file}: {token_count} tokens")

                except Exception as e:
                    print(f"Error reading {file}: {e}")

print(f"\nResults saved to: {output_csv}")