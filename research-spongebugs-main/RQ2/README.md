# RQ1 : Assessing Sorald’s Likelihood of Introducing New Violations

## Folder Structure
There are two subfolders.

### new-errors
- before_csv_errors_v1.csv - This CSV file contains all SonarQube violations detected in the original code, based on a quality profile with 673 Java rules.
- after_csv_errors_v1.csv - This CSV file contains all SonarQube violations detected in the fixed code, based on a quality profile with 673 Java rules.
- make_new_error_v1.py - These scripts analyze the above CSV files to identify violations newly introduced during the repair process. The results are saved in new_errors_only_v1.csv, which lists all the newly introduced violations.
- new_errors_only_v1.csv - This file is the output of executing make_new_error_v1.py.
- all_data_heatmap.py - This script is executed to visualize the newly introduced errors by type and severity.
- bar_graph_21_rules.py - This script is executed to visualize the frequency of violation types introduced by Sorald.

### sampling
To validate our strategy for identifying new errors, we manually analyzed a sample of the newly introduced violations.
- new_errors_only_v1.csv : This is the CSV file containing the new errors obtained in the previous steps.
- sampling.py : This script is executed to extract a sample from the total set of new errors. The output is saved in sampled_errors.csv.
- sampled_errors_verified.csv : This CSV file contains the manual verification results for the new errors.

