import os
import subprocess

# Source and output directories
SRC_DIR = "spongebugs\com\sorald"
BIN_DIR = "spongebugs\com\sorald"

# Create bin directory if it doesn't exist
os.makedirs(BIN_DIR, exist_ok=True)

# Walk through all .java files
for root, dirs, files in os.walk(SRC_DIR):
    for file in files:
        if file.endswith(".java"):
            file_path = os.path.join(root, file)
            print(f"Compiling {file_path}...")
            result = subprocess.run(
                ["javac", "-d", BIN_DIR, file_path],
                capture_output=True,
                text=True
            )
            if result.returncode == 0:
                print("Compiled successfully.\n")
            else:
                print("Error compiling file:")
                print(result.stderr)
                print("Skipping.\n")

print("Compilation finished.")
