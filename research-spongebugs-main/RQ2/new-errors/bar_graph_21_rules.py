import pandas as pd
import matplotlib.pyplot as plt

selected_rules = [
   "S103", "S106", "S109", "S1106", "S1107", "S112", "S1120", "S115",
   "S11python20", "S121", "S122", "S139", "S1774", "S1858", "S1872",
   "S2039", "S2095", "S2148", "S2159", "S3400", "S4248", "S4719"
]
df = pd.read_csv("new_errors_only_v1.csv")

filtered_df = df[df["rule"].isin(selected_rules)]

# Get value counts and sort by frequency (descending order)
rule_counts = filtered_df["rule"].value_counts()

plt.figure(figsize=(14, 8))
bars = plt.bar(rule_counts.index, rule_counts.values, color='skyblue')

# Add value labels on top of bars with larger font
for bar in bars:
    height = bar.get_height()
    plt.text(bar.get_x() + bar.get_width()/2, height, str(height),
             ha='center', va='bottom', fontsize=12, fontweight='bold')

plt.xlabel("Rule", fontsize=14, fontweight='bold')
plt.ylabel("Error Count", fontsize=14, fontweight='bold')
#plt.title("Frequency of Violations Introduced by Sorald (Ordered by Frequency)", 
#          fontsize=16, fontweight='bold')
plt.xticks(rotation=45, fontsize=14)
plt.yticks(fontsize=12)
plt.tight_layout()
#plt.grid(axis='y', linestyle='--', alpha=0.7)

plt.show()