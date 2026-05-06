import pandas as pd

df = pd.read_csv('class_level_code_metrics_fixed.csv')
df = df[['file', 'class', 'noc', 'dit', 'lcom', 'wmc', 'cbo', 'rfc', 'loc', 'publicFieldsQty']]
df['file'] = df['file'].str.extract(r'([^/\\]+\.java)$')

aggregated_noc = df.groupby('file', as_index=False)['noc'].sum()
aggregated_dit = df.groupby('file', as_index=False)['dit'].max()
aggregated_lcom = df.groupby('file', as_index=False)['lcom'].sum()
aggregated_wmc = df.groupby('file', as_index=False)['wmc'].sum()
aggregated_cbo = df.groupby('file', as_index=False)['cbo'].sum()
aggregated_rfc = df.groupby('file', as_index=False)['rfc'].sum()
aggregated_loc = df.groupby('file', as_index=False)['loc'].sum()
aggregated_npa = df.groupby('file', as_index=False)['publicFieldsQty'].sum()
aggregated_npa.rename(columns={'publicFieldsQty': 'npa'}, inplace=True)


aggregated_metrics = pd.merge(aggregated_noc, aggregated_dit, on='file')
aggregated_metrics = pd.merge(aggregated_metrics, aggregated_lcom, on='file')
aggregated_metrics = pd.merge(aggregated_metrics, aggregated_wmc, on='file')
aggregated_metrics = pd.merge(aggregated_metrics, aggregated_cbo, on='file')
aggregated_metrics = pd.merge(aggregated_metrics, aggregated_rfc, on='file')
aggregated_metrics = pd.merge(aggregated_metrics, aggregated_loc, on='file')
aggregated_metrics = pd.merge(aggregated_metrics, aggregated_npa, on='file')
aggregated_metrics.to_csv('post_repair_selected_metrics.csv', index=False)
