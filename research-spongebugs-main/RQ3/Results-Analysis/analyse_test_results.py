import re
import csv

def analyze_log_file(log_file_path, output_csv_path):
    with open(log_file_path, 'r') as file:
        lines = file.readlines()

    results = []
    current_class = None
    total_tests = 0
    failures = 0
    private_method_errors = 0
    no_class_def_errors = 0
    no_assertion_errors = 0

    for i, line in enumerate(lines):
        if line.startswith("Running test:"):
            if current_class:
                # Save results of previous class
                results.append([
                    current_class, total_tests,
                    total_tests - failures,
                    failures,
                    private_method_errors,
                    no_class_def_errors,
                    no_assertion_errors
                ])
            # Reset counters
            current_class = line.split("Running test:")[1].strip()
            total_tests = 0
            failures = 0
            private_method_errors = 0
            no_class_def_errors = 0
            no_assertion_errors = 0

        elif line.startswith("Tests run:"):
            match = re.search(r"Tests run:\s*(\d+),\s*Failures:\s*(\d+)", line)
            if match:
                total_tests = int(match.group(1))
                failures = int(match.group(2))

        elif "tried to access private method" in line:
            private_method_errors += 1

        elif "NoClassDefFoundError" in line:
            no_class_def_errors += 1
        
        elif "AssertionError" in line:
            no_assertion_errors += 1
        
        elif line.startswith("OK ("):
            match = re.search(r"OK\s+\((\d+)\s+tests?\)", line)
            if match:
                total_tests = int(match.group(1))
                failures = 0

    # Capture last class
    if current_class:
        results.append([
            current_class, total_tests,
            total_tests - failures,
            failures,
            private_method_errors,
            no_class_def_errors,
            no_assertion_errors
        ])

    # Write to CSV
    with open(output_csv_path, 'w', newline='') as csvfile:
        writer = csv.writer(csvfile)
        writer.writerow([
            "Test Class", "Total Tests", "Passed", "Failed",
            "Private Method Failures", "NoClassDefFoundError Failures", "No Assertion Errors"
        ])
        writer.writerows(results)

    print(f"Results saved to {output_csv_path}")
    # print total asserion errors in the scv : get sum
    assertion_errors = sum([row[6] for row in results])
    print(f"Total Assertion Errors: {assertion_errors}")

# Example usage
analyze_log_file("all_test_results_after.log", "test_summary.csv")
