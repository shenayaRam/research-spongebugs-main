# RQ3 : Evaluating Spongebug’s Impact on Code Semantics

The tests were genrated using EvoSuite. <br>

EvoSuite Version : 1.2.0

Futher dependencies used to run tests : junit-4.13.2.jar , hamcrest-core-1.3.jar

## Folder Structure
There are two subfolders.

### Test-Execution
All the generated tests files are inside evosuite/com/spongebugs folder.

- run_all_tests.sh file was used to run these tests on the original code file.

- all_test_results_before.log - This is the log file generated after running tests on the original code. Based on this log, failed test cases are removed before running tests on the repaired code.

The run_all_tests.sh script can also be used to run tests on the repaired code, with minor modifications.

- statistics.csv - This includes all the test metrics like coverage goals and other information.
- tests_metrics_analyser.py - This is used to calcualte average test coverage and other metrics

### Results-Analysis

There are several log files included in this folder.
 - all_test_results_after.log - Log file generated when tests were run on fixed code.
 - all_test_results_before_cleaned.log - Log file generated when tests were run on original code after removing failing tests.
 - all_test_results_before.log - Log file generated when all tests were run on original code.

The all_test_results_after.log file was analyzed to determine how many test failures occurred after repairing the code.
- analyse_test_results.py - This is executed to analyse all_test_results_after.log and categorize the failures. This generates test_summary.csv.
- test_results.py - This is used to print all the test results.
- bar_chart.py - To visualize the distribution of test failures by failure type
