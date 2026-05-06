import shutil
import os

filtered_file_paths_file = 'n_files_paths.txt'
source_root = '../Preprocessing'  # base folder of your files
output_directory = 'n_files'      # flat folder for all files

# Create output folder if it doesn't exist
if not os.path.exists(output_directory):
    os.makedirs(output_directory)

# Read file paths
with open(filtered_file_paths_file, 'r') as f:
    file_paths = [line.strip() for line in f]

for file_path in file_paths:
    try:
        full_source_path = os.path.join(source_root, file_path)
        if os.path.exists(full_source_path):
            file_name = os.path.basename(file_path)  # get only the file name
            shutil.copy(full_source_path, os.path.join(output_directory, file_name))
            print(f"Copied {full_source_path} to {output_directory}/{file_name}")
        else:
            print(f"File {full_source_path} does not exist!")
    except Exception as e:
        print(f"Error copying {file_path}: {e}")

print("File copying completed!")
import shutil
import os

filtered_file_paths_file = 'n_files_paths.txt'
source_root = '../Preprocessing'  # base folder of your files
output_directory = 'n_files'      # flat folder for all files

# Create output folder if it doesn't exist
if not os.path.exists(output_directory):
    os.makedirs(output_directory)

# Read file paths
with open(filtered_file_paths_file, 'r') as f:
    file_paths = [line.strip() for line in f]

for file_path in file_paths:
    try:
        full_source_path = os.path.join(source_root, file_path)
        if os.path.exists(full_source_path):
            file_name = os.path.basename(file_path)  # get only the file name
            shutil.copy(full_source_path, os.path.join(output_directory, file_name))
            print(f"Copied {full_source_path} to {output_directory}/{file_name}")
        else:
            print(f"File {full_source_path} does not exist!")
    except Exception as e:
        print(f"Error copying {file_path}: {e}")

print("File copying completed!")
