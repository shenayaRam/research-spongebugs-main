import os
import subprocess
import glob
import re

source_dir = "src/main/java/com/spongebugs"
error_log = "compilation_errors.log"

with open(error_log, 'w') as log_file:
    log_file.truncate(0)

java_files = glob.glob(os.path.join(source_dir, "*.java"))

failed_files = []

for java_file in java_files:
    try:
        subprocess.run(['javac', java_file], stderr=subprocess.PIPE, check=True)
        print(f"Compiled {java_file} successfully.")
    except subprocess.CalledProcessError as e:
        with open(error_log, 'ab') as log_file:
            log_file.write(e.stderr)
        
        failed_files.append(java_file)

if failed_files:
    print("The following files failed to compile:")
    
    for failed_file in failed_files:
        print(failed_file)
    
    for file in failed_files:
        if os.path.exists(file):
            print(f"Deleting {file}...")
            os.remove(file)
else:
    print("All files compiled successfully!")
