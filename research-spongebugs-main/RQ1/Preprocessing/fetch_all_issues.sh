#!/bin/bash

# -------------------------------
# Configuration
# -------------------------------
TOKEN="squ_e2eaf3bb32efc9c7fd900d7af433965a3071fca7"
PROJECT_KEY="before_spongebugs"
HOST="http://localhost:9000"
OUTPUT="before_spongebugs.json"
PAGE_SIZE=500

# --------------------------------
# Get total number of OPEN issues
# from the latest analysis
# --------------------------------
TOTAL=$(curl -s -u "$TOKEN:" \
  "$HOST/api/issues/search?componentKeys=$PROJECT_KEY&ps=1&resolved=false" \
  | jq '.total')

if [ "$TOTAL" -eq 0 ]; then
  echo "No issues found."
  echo "[]" > "$OUTPUT"
  exit 0
fi

PAGES=$(( (TOTAL + PAGE_SIZE - 1) / PAGE_SIZE ))

echo "Total issues: $TOTAL"
echo "Fetching $PAGES pages..."

# --------------------------------
# Fetch all pages
# --------------------------------
all_issues=()

for ((p=1; p<=PAGES; p++)); do
  echo "Fetching page $p..."
  page_json=$(curl -s -u "$TOKEN:" \
    "$HOST/api/issues/search?componentKeys=$PROJECT_KEY&resolved=false&ps=$PAGE_SIZE&p=$p")

  issues=$(echo "$page_json" | jq '.issues')
  all_issues+=("$issues")
done

# --------------------------------
# Merge into one JSON array
# --------------------------------
printf '%s\n' "${all_issues[@]}" | jq -s 'add' > "$OUTPUT"

echo "All issues saved to $OUTPUT"
