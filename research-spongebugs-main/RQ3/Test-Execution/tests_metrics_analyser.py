import pandas as pd

# Load your CSV file
df = pd.read_csv("statistics.csv")

# Clean column names if needed
df.columns = df.columns.str.strip()  # remove trailing spaces in headers

# Convert Coverage to numeric if it's not already
df['Coverage'] = pd.to_numeric(df['Coverage'], errors='coerce')
df['Total_Goals'] = pd.to_numeric(df['Total_Goals'], errors='coerce')
df['Covered_Goals'] = pd.to_numeric(df['Covered_Goals'], errors='coerce')

# --- Overall Averages ---
overall_avg_coverage = df['Coverage'].mean()
overall_avg_covered_goals = df['Covered_Goals'].sum()
overall_avg_total_goals = df['Total_Goals'].sum()

print("=== Overall Averages ===")
print(f"Average Coverage: {overall_avg_coverage:.2f}")
print(f"Total Covered Goals: {overall_avg_covered_goals:.2f}")
print(f"Total Goals: {overall_avg_total_goals:.2f}")

# --- Per Criterion Averages ---
print("\n=== Averages by Coverage Criterion ===")
grouped = df.groupby('criterion').agg({
    'Coverage': 'mean',
    'Covered_Goals': 'mean',
    'Total_Goals': 'mean'
}).round(2)

print(grouped)
