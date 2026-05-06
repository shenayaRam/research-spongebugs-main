# RQ1 : Evaluating Sorald's Fixing Capability

# Folder Structure

- Preprocessing : This folder contains all the resources related to preprocessing the original Stack Overflow dataset.
- N-Files : This folder contains the code used to extract Java code snippets that violate one or more of the 30 rules fixable by Sorald.
- Spongebugs : This folder contains the sjar for running Spongebugs and instructions, along with the corresponding fixed code.
- Results : This folder contains resources related to the SonarQube violation JSON files generated before and after the fixes, as well as our code used to represent the findings.

Below is more detailed information about the structure of the subfolders mentioned above.

### 1. Preprocessing
The original Stack Overflow dataset contained 8,010 Java code snippets. During the preprocessing stage, we renamed the files to match their respective public class names, added necessary package declarations, and removed any files that could not be compiled.

**Files**<br>
- rename_files.py - To rename the java files to match their respective public class names. <br>
- update_package_lines.py - To add necessary package declarations. <br>
- remove_uncompilable_files.py - To compile the Java code snippets and delete any files that couldn't be deleted. <br>
- src - This folder has all the compilable java code snippets along with the compiled .class files (7828 in total) <br>

**NOTE : Java code snippets were compiled with Java JDK 17**<br>

### 2. N-Files 
From the 7828 compilable Java files, we selected the files which are violating any of the Spongebugs fixable 11 rules.

**Files**<br>
- sonarqube_analysis.json - SonarQube analysis results (11 Spongebugs  Fixable Quality Profile)
- select_n_files.py - According to the SonarQube results, we need to extract the list of file names that violate any of the 30 fixable rules. This Python script is designed for that purpose.
- n_files_paths.txt - TThis is the output after running select_n_files.py. It contains the names of the Java code snippets that violate any of the rules fixable by Sorald.
- move_n_files.py - This script is used to move the relevant Java files into a separate folder named n_files.
- n_files - This folder is created by running move_n_files.py. It contains 2,393 Java snippets that were identified as violating at least one of the rules fixable by Sorald.

SonarQube Version : 25.3.0.104237

### 3. Spongebugs 
We applied Sorald to the 4057 Java code snippets. To do this, we first created a basic Maven project structure, which includes the pom.xml file and other standard directories.


The repaired code can be found in the src/main/java/com/spongebugs folder.

Sorald Version : 0.8.6

### 4. Results
This folder contains the code used to determine how many violations were fixed, among other analyses. It also includes two subfolders for organizing related resources.

#### processing folder
- before_spongebugs.json - This file contains all the SonarQube violations detected in the original code, based on a quality profile with 10 violation types.
- after_spongebugs.json - This file contains all the SonarQube violations detected after the repair, based on the quality profile with 10 violation types.
- make_before_csv.py / make_aftercsv.py - These scripts generate the files before_csv.csv and after_csv.csv, which contain all the violations in CSV format.

#### results folder
This folder contains files for evaluating the number of bugs fixed, the list of fixed bugs, and code to present the results.

- get_fixed_errors.py - This script is executed to obtain fixed_errors.csv analysing before_csv.csv and after_csv.csv.
- fixed_errors_percentage.py - By analyzing fixed_errors.csv, we calculate the number of errors fixed and their respective fixing percentages. The results are saved in table_fixed_percentage.csv.

