import pandas as pd
import numpy as np
import matplotlib.pyplot as plt
from scipy.stats import rankdata

pre = pd.read_csv("pre_repair_selected_metrics.csv")
post = pd.read_csv("post_repair_selected_metrics.csv")

assert all(pre['file'] == post['file'])

metrics = ['loc', 'wmc', 'cbo', 'rfc', 'lcom']
mean_signed_ranks = {}

for metric in metrics:
    diff = post[metric] - pre[metric]
    non_zero_diff = diff[diff != 0]
    
    if len(non_zero_diff) == 0:
        mean_signed_ranks[metric] = 0
        continue
    
    ranks = rankdata(np.abs(non_zero_diff))
    signed_ranks = ranks * np.sign(non_zero_diff)
    
    mean_signed_ranks[metric] = np.mean(signed_ranks)

rank_df = pd.DataFrame.from_dict(mean_signed_ranks, orient='index', columns=['mean_signed_rank'])
rank_df = rank_df.sort_values('mean_signed_rank')

print("Mean Signed Ranks of Metric Deltas (Post - Pre):")
print(rank_df)

plt.rcParams.update({
    'font.size': 14,
    'axes.titlesize': 18,
    'axes.labelsize': 16,
    'xtick.labelsize': 14,
    'ytick.labelsize': 14
})

plt.figure(figsize=(10, 6))
bars = plt.bar(rank_df.index, rank_df['mean_signed_rank'], color='skyblue', width=0.6)
plt.axhline(0, color='gray', linestyle='--', linewidth=2)

#plt.title('Mean Signed Ranks of Metric Deltas (Post - Pre)', fontsize=18, pad=20)
plt.ylabel('Mean Signed Rank', fontsize=16)
plt.xlabel('Metric', fontsize=16)
plt.xticks(rotation=45, fontsize=14)
plt.yticks(fontsize=14)

for bar in bars:
    if bar.get_height() < 0:
        bar.set_color('salmon')

for bar in bars:
    height = bar.get_height()
    plt.text(bar.get_x() + bar.get_width()/2., height + (0.5 if height >= 0 else -0.5),
             f'{height:.1f}', ha='center', va='bottom' if height >= 0 else 'top', 
             fontsize=12)

plt.tight_layout()
plt.savefig("mean_signed_ranks_histogram.png", dpi=300, bbox_inches='tight')
plt.show()