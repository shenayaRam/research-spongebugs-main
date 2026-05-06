import os
import re

SOURCE_ROOT = "src/main/java"

for root, _, files in os.walk(SOURCE_ROOT):
    for filename in files:
        if not filename.endswith(".java"):
            continue

        file_path = os.path.join(root, filename)
        print(f"Processing file: {file_path}")

        # Derive package name from path relative to source root
        relative_path = os.path.relpath(root, SOURCE_ROOT)
        package_name = relative_path.replace(os.sep, ".")

        # Handle default package (unlikely, but safe)
        if package_name == ".":
            package_line = None
        else:
            package_line = f"package {package_name};\n"

        with open(file_path, "r+", encoding="utf-8") as file:
            lines = file.readlines()

            package_regex = re.compile(r'^\s*package\s+[\w.]+\s*;')
            package_found = False

            for i, line in enumerate(lines):
                if package_regex.match(line):
                    package_found = True
                    if package_line and line != package_line:
                        lines[i] = package_line
                        print(f"✔ Updated package → {package_name}")
                    break

            if not package_found and package_line:
                lines.insert(0, package_line)
                print(f"✔ Added package → {package_name}")

            file.seek(0)
            file.truncate()
            file.writelines(lines)
