import pandas as pd
import seaborn as sns
import matplotlib.pyplot as plt

# Load the dataset
df = pd.read_csv('new_errors_only_v1.csv')

# Group and count by 'type' and 'severity'
grouped_data = df.groupby(['type', 'severity']).size().unstack(fill_value=0)

# Compute total number of errors
total_errors = df.shape[0]

# Set larger font globally
plt.rcParams.update({
    'font.size': 14,
    'axes.titlesize': 18,
    'axes.labelsize': 16,
    'xtick.labelsize': 14,
    'ytick.labelsize': 14
})

# Plotting the heatmap with larger figure size
plt.figure(figsize=(12, 8))
sns.heatmap(grouped_data, 
           annot=True, 
           cmap='coolwarm', 
           fmt='d', 
           cbar=True,
           annot_kws={'size': 14},  # Font size for annotations
           cbar_kws={'shrink': 0.8})  # Adjust colorbar size

plt.title(f'Bug and Code Smell Counts by Severity (Total Errors: {total_errors})', 
          fontsize=18, pad=20)
plt.xlabel('Severity', fontsize=16)
plt.ylabel('Type', fontsize=16)

# Set tick label sizes
plt.xticks(fontsize=14)
plt.yticks(fontsize=14)

plt.tight_layout()
plt.show()