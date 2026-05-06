import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns
from scipy.stats import wilcoxon

pre_df = pd.read_csv("pre_repair_selected_metrics.csv")
post_df = pd.read_csv("post_repair_selected_metrics.csv")

merged_df = pd.merge(pre_df, post_df, on="file", suffixes=('_pre', '_post'))

metrics = ['noc', 'dit', 'lcom', 'wmc', 'cbo', 'rfc', 'loc', 'npa']
for metric in metrics:
    merged_df[f'{metric}_delta'] = merged_df[f'{metric}_post'] - merged_df[f'{metric}_pre']

delta_columns = ['file'] + [f'{m}_delta' for m in metrics]
merged_df[delta_columns].to_csv("metric_deltas.csv", index=False)


print("Statistical Tests:")
for metric in metrics:
    pre = merged_df[f"{metric}_pre"]
    post = merged_df[f"{metric}_post"]
    delta = post - pre
    try:
        w_stat, w_pval = wilcoxon(post, pre)
        print(f"\nMetric: {metric}")
        print(f"  Wilcoxon Test     p-value = {w_pval:.4f}")
        print(f"  Wilcoxon Statistic = {w_stat:.4f}")
    except ValueError as e:
        print(f"\nMetric: {metric} - Test error: {e}")
