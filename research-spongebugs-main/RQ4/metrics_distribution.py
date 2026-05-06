import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

metrics_df = pd.read_csv('pre_repair_selected_metrics.csv')

plt.rcParams.update({
    'font.size': 16,
    'axes.titlesize': 20,
    'axes.labelsize': 16,
    'xtick.labelsize': 14,
    'ytick.labelsize': 14
})

plt.figure(figsize=(20, 14))

numeric_columns = metrics_df.select_dtypes(include=['float64', 'int64']).columns
for i, column in enumerate(numeric_columns, 1):
    plt.subplot(3, 3, i)
    sns.kdeplot(metrics_df[column], fill=True)
    
    
    #plt.title(column, fontsize=18, pad=20)
    plt.xlabel(column, fontsize=20)
    plt.ylabel('Frequency', fontsize=16)
    
    
    plt.xticks(fontsize=14)
    plt.yticks(fontsize=14)

plt.tight_layout(pad=3.0, h_pad=3.0, w_pad=2.0)

plt.savefig("distribution_plots.png", dpi=300, bbox_inches='tight')
plt.show()