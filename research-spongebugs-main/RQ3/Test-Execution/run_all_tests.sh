#!/bin/bash

# Base directory containing compiled .java files
BASE_DIR="evosuite-tests/com/sorald"

# Classpath setup


CP=".:/mnt/c/Users/Jojom/marojm1/skool/research-spongebugs/RQ3/Test-Execution/evosuite-1.2.0.jar:/mnt/c/Users/Jojom/marojm1/skool/research-spongebugs/RQ3/Test-Execution/junit-4.13.2.jar:/mnt/c/Users/Jojom/marojm1/skool/research-spongebugs/RQ3/Test-Execution/hamcrest-core-1.3.jar:/mnt/c/Users/Jojom/marojm1/skool/research-spongebugs/RQ3/Test-Execution/spongebugs"

LOG_FILE="all_test_results_after.log"
echo "Starting tests at $(date)" > "$LOG_FILE"
echo "----------------------------------------" >> "$LOG_FILE"

# Loop through all .java files that don't contain "scaffolding"
find "$BASE_DIR" -name "*.java" ! -iname "*scaffolding*" | while read -r javafile; do
    # Remove BASE_DIR prefix and .java extension
    relative_path="${javafile#$BASE_DIR/}"
    class_name="${relative_path%.java}"

    # Remove leading "com/sorald/" if it's already there
    stripped_name="${class_name#com/sorald/}"

    # Replace slashes with dots to convert to Java class name
    fqcn=$(echo "$stripped_name" | tr '/' '.')

    # Final class name with enforced prefix
    fqcn="com.sorald.$fqcn"

    # Run the test and append to the single log file
    echo "Running test: $fqcn" | tee -a "$LOG_FILE"
    echo "----------------------------------------" >> "$LOG_FILE"
    java -cp "$CP" org.junit.runner.JUnitCore "$fqcn" >> "$LOG_FILE" 2>&1 < /dev/null
    echo -e "\nFinished test: $fqcn\n" >> "$LOG_FILE"
    echo "----------------------------------------" >> "$LOG_FILE"
done

echo "All tests completed at $(date)" >> "$LOG_FILE"
