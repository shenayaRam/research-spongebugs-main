# This script renames Java files in a specified directory to match the name of 
# the public class defined within each file.

import os
import re
import shutil

directory = "src/main/java/com/spongebugs"

for filename in os.listdir(directory):
    if filename.endswith(".java"):
        file_path = os.path.join(directory, filename)
        print(f"Processing file: {file_path}")

        with open(file_path, 'r') as file:
            content = file.read()
            match = re.search(r'public class (\w+)', content)
            if match:
                class_name = match.group(1)
                print(f"Extracted class name: {class_name}")

                if class_name != os.path.splitext(filename)[0]:
                    new_file_path = os.path.join(directory, f"{class_name}.java")
                    shutil.move(file_path, new_file_path)
                    print(f"Renamed '{file_path}' to '{new_file_path}'")
                else:
                    print(f"No renaming needed for '{file_path}'")
            else:
                print(f"No public class found in '{file_path}'")
