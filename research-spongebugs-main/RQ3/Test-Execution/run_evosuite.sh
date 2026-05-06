#!/bin/bash

BIN_DIR="bin"
EVOSUITE_JAR="/c/Users/user/skool/research-spongebugs/RQ3/evosuite-1.2.0.jar"
SEARCH_BUDGET=300
TIMEOUT_SEC=300 # Max seconds per class
SKIPPED_CSV="skipped_files.csv"

echo "Starting EvoSuite (resume mode enabled)..."

# Create CSV file with header if it doesn't exist
if [ ! -f "$SKIPPED_CSV" ]; then
    echo "class_name" > "$SKIPPED_CSV"
fi

find "$BIN_DIR" -name "*.class" | while read classfile; do
    # Skip inner classes
    if [[ "$classfile" == *"$"* ]]; then
        continue
    fi

    # Convert class path → fully qualified name
    class_name=$(echo "$classfile" | sed "s|$BIN_DIR/||;s|/|.|g;s|\.class$||")

    # Convert class path → expected EvoSuite test file path
    test_path=$(echo "$classfile" | sed "s|$BIN_DIR|evosuite-tests|;s|\.class$|_ESTest.java|")

    if [ -f "$test_path" ]; then
        echo "Skipping $class_name (already generated)"
        continue
    fi

    echo "Generating tests for $class_name (timeout ${TIMEOUT_SEC}s)..."

    # Run EvoSuite with timeout
    if timeout $TIMEOUT_SEC java -jar "$EVOSUITE_JAR" \
        -class "$class_name" \
        -projectCP "$BIN_DIR" \
        -Dsearch_budget=$SEARCH_BUDGET; then
        echo "Completed $class_name"
    else
        echo "Timeout/Failed for $class_name. Logging to $SKIPPED_CSV"
        echo "$class_name" >> "$SKIPPED_CSV"
    fi
done

echo "Done (resume-safe)."
