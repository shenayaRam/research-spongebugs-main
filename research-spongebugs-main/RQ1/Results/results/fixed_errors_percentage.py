import pandas as pd

# Read CSV files
before_df = pd.read_csv("before_csv.csv")
fixed_df = pd.read_csv("fixed_errors.csv")
after_df = pd.read_csv("after_csv.csv")

# Count violations per rule
before_counts = before_df['rule'].value_counts().reset_index()
before_counts.columns = ['Rule', 'Violation Count Before']

fixed_counts = fixed_df['rule'].value_counts().reset_index()
fixed_counts.columns = ['Rule', 'Violations Fixed']

after_counts = after_df['rule'].value_counts().reset_index()
after_counts.columns = ['Rule', 'Violation Count After']

# Merge all counts into one DataFrame
summary_df = pd.merge(before_counts, fixed_counts, on='Rule', how='left')
summary_df = pd.merge(summary_df, after_counts, on='Rule', how='left')

# Fill missing counts with 0
summary_df['Violations Fixed'] = summary_df['Violations Fixed'].fillna(0).astype(int)
summary_df['Violation Count After'] = summary_df['Violation Count After'].fillna(0).astype(int)

# Calculate fixed percentage per rule
summary_df['Fixed Percentage'] = (
    (summary_df['Violation Count Before'] - summary_df['Violation Count After'])
    / summary_df['Violation Count Before'].replace(0, 1)
) * 100
summary_df['Fixed Percentage'] = summary_df['Fixed Percentage'].round(2)

# -------------------------------
# Add TOTAL row
# -------------------------------
total_before = summary_df['Violation Count Before'].sum()
total_fixed = summary_df['Violations Fixed'].sum()
total_after = summary_df['Violation Count After'].sum()
total_fixed_percentage = round((total_before - total_after) / total_before * 100, 2) if total_before else 0

total_row = pd.DataFrame([{
    'Rule': 'TOTAL',
    'Violation Count Before': total_before,
    'Violations Fixed': total_fixed,
    'Violation Count After': total_after,
    'Fixed Percentage': total_fixed_percentage
}])

summary_df = pd.concat([summary_df, total_row], ignore_index=True)

# Output
print(summary_df)

# Save to CSV
summary_df.to_csv("table_fixed_percentage.csv", index=False)

