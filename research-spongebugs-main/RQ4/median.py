import pandas as pd
import matplotlib.pyplot as plt
import numpy as np

pre_df = pd.read_csv("pre_repair_selected_metrics.csv")
post_df = pd.read_csv("post_repair_selected_metrics.csv")

merged_df = pd.merge(pre_df, post_df, on="file", suffixes=('_pre', '_post'))

metrics = ['lcom', 'wmc', 'cbo', 'rfc', 'loc']

pre_medians = [merged_df[f"{m}_pre"].median() for m in metrics]
post_medians = [merged_df[f"{m}_post"].median() for m in metrics]

plt.rcParams.update({
    'font.size': 14,
    'axes.titlesize': 18,
    'axes.labelsize': 16,
    'xtick.labelsize': 14,
    'ytick.labelsize': 14,
    'legend.fontsize': 14
})

x = np.arange(len(metrics))
width = 0.2

plt.figure(figsize=(10, 7))

bars1 = plt.bar(x - width/2, pre_medians, width, label='Pre Median', color='skyblue')
bars2 = plt.bar(x + width/2, post_medians, width, label='Post Median', color='dodgerblue')

def add_labels(bars, values, offset=0.02):
    for bar, val in zip(bars, values):
        plt.text(bar.get_x() + bar.get_width()/2, bar.get_height() + offset,
                 f"{val:.1f}", ha='center', va='bottom', fontsize=12)

add_labels(bars1, pre_medians)
add_labels(bars2, post_medians)

plt.ylabel('Value', fontsize=16)
#plt.title('Median Metric Values : Pre vs Post Repair', fontsize=18, pad=20)
plt.xticks(x, metrics, fontsize=14)
plt.yticks(fontsize=14)
plt.legend(fontsize=14)

# plt.grid(axis='y', linestyle='--', alpha=0.5)

plt.tight_layout()

plt.savefig("pre_post_median_final.png", dpi=300, bbox_inches='tight')
plt.show()