
# This script takes a SonarQube issues CSV, counts how often 
# specific rules appear, and creates a clean summary report of violations per rule.

import pandas as pd
rules = [

    "S4973", "S2111", "S1192", "S1643",
    "S2130", "S1132", "S2129", "S2864", "S1155", "S1596"
]

# Read CSV files
before_df = pd.read_csv("before_csv.csv")

# Count violations per rule
before_counts = before_df['rule'].value_counts()

# Create summary DataFrame using rules array
summary_df = pd.DataFrame({'Rule': rules})

summary_df['Violations Count '] = (
    summary_df['Rule'].map(before_counts).fillna(0).astype(int)
)

# Output results
print(summary_df)

# Save to CSV
summary_df.to_csv("errors.csv", index=False)
