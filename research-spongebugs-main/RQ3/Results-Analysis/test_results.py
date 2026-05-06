import pandas as pd

# Read the CSV file into a pandas DataFrame
df = pd.read_csv('test_summary.csv')

# Calculate totals for each column
total_tests = df['Total Tests'].sum()
total_passed = df['Passed'].sum()
total_failed = df['Failed'].sum()
total_private_method_failures = df['Private Method Failures'].sum()
total_no_class_def_found_errors = df['NoClassDefFoundError Failures'].sum()
total_no_assertion_errors = df['No Assertion Errors'].sum()

# Print the results
print(f"Total Tests Ran: {total_tests}")
print(f"Total Passed: {total_passed}")
print(f"Total Failed: {total_failed}")
print(f"Total Private Method Failures: {total_private_method_failures}")
print(f"Total NoClassDefFoundError Failures: {total_no_class_def_found_errors}")
print(f"Total No Assertion Errors: {total_no_assertion_errors}")
