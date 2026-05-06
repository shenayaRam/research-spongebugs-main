#!/bin/bash

BIN_DIR="bin"
EVOSUITE_JAR="/c/Users/user/skool/research-spongebugs/RQ3/evosuite-1.2.0.jar"
SEARCH_BUDGET=600
TIMEOUT_SEC=700
SKIPPED_CSV="skipped_files.csv"

echo "Starting EvoSuite (CSV-driven mode)..."

# Hard fail if CSV does not exist
if [ ! -f "$SKIPPED_CSV" ]; then
    echo "ERROR: $SKIPPED_CSV not found"
    exit 1
fi

# Read CSV, skip header
tail -n +2 "$SKIPPED_CSV" | while read -r class_name; do
    # Skip empty lines
    [ -z "$class_name" ] && continue

    echo "Processing $class_name (timeout ${TIMEOUT_SEC}s)..."

    if timeout "$TIMEOUT_SEC" java -jar "$EVOSUITE_JAR" \
        -class "$class_name" \
        -projectCP "$BIN_DIR" \
        -Dsearch_budget="$SEARCH_BUDGET"; then
        echo "Completed $class_name"
    else
        echo "Failed/Timeout for $class_name"
    fi
done

echo "Done (CSV-only execution)."
