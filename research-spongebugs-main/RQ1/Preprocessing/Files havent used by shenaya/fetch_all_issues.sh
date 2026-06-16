
#!/bin/bash

# -------------------------------
# Configuration
# -------------------------------
TOKEN="squ_4a6f71854a36a6bdb61a6b50d9a11de99124ab1b"
PROJECT_KEY="new-java-project-for-7829"
HOST="http://localhost:9000"
OUTPUT="before_LLM.json"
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
