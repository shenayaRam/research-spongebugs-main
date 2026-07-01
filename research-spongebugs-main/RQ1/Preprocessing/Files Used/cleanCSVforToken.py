# This script takes a list of filenames from new_files.txt, looks for those 
# filenames in the file column of token_counts.csv, keeps only the matching rows, 
# and saves the result as token_counts_filtered.csv.

import pandas as pd

# =========================
# FILE PATHS
# =========================
FILE_LIST = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\N-Files\new_files.txt"
CSV_FILE  = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\token_counts.csv"
OUTPUT    = r"C:\research-spongebugs-main\research-spongebugs-main\RQ1\Preprocessing\token_counts_filtered.csv"

COLUMN_NAME = "File"

# =========================
# LOAD TXT LIST
# =========================
with open(FILE_LIST, "r", encoding="utf-8") as f:
    allowed = set(line.strip() for line in f if line.strip())

print(f"[INFO] Allowed files: {len(allowed)}")


# =========================
# LOAD CSV
# =========================
df = pd.read_csv(CSV_FILE)

print(f"[INFO] Rows before: {len(df)}")

# =========================
# FILTER CSV
# =========================
if COLUMN_NAME not in df.columns:
    raise ValueError(f"Column '{COLUMN_NAME}' not found. Available columns: {list(df.columns)}")

filtered_df = df[df[COLUMN_NAME].astype(str).isin(allowed)]

print(f"[INFO] Rows after: {len(filtered_df)}")


# =========================
# SAVE OUTPUT
# =========================
filtered_df.to_csv(OUTPUT, index=False)

print(f"[DONE] Saved to: {OUTPUT}")