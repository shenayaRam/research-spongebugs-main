import os

folder = "n_files"
# Count only files (not folders)
file_count = len([
    f for f in os.listdir(folder)
    if os.path.isfile(os.path.join(folder, f))
])

print("Number of files:", file_count)