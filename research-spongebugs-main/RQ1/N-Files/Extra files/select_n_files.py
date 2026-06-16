# This script reads a JSON file containing code issues, extracts the file paths 
# from the 'component' field, and writes the unique file paths to a new text file. 
# The input JSON is expected to have a structure where each issue has a 'component' 
# field that includes the file path, possibly prefixed by a project name 
# (e.g., "before_spongebugs:n_files/C102760.java"). The output will be a list of
# unique file paths, one per line.

import json
import os

base_dir = os.path.dirname(__file__)
input_file = os.path.join(base_dir, 'before_rq2.json')

with open(input_file, 'r') as f:
    data = json.load(f)

file_paths = set()  # use a set to avoid duplicates

for issue in data:
    # 'component' has the full path, e.g., "before_spongebugs:n_files/C102760.java"
    # we can split to get only the path after the colon
    component = issue.get("component", "")
    if ":" in component:
        path = component.split(":", 1)[1]
        file_paths.add(path)
    else:
        file_paths.add(component)

#output_file = 'n_files_paths.txt'
output_file = 'new_files.txt'
with open(output_file, 'w') as f:
    for path in sorted(file_paths):  # sorted for readability
        f.write(path + '\n')

print(f"Filtered file paths have been written to '{output_file}'")
