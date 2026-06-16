The code has issues in the following areas:

1. The `Scanner` object is not properly closed after reading from a file.
2. The `name.equals(fileName.toUpperCase())` and `gender.equals(fileGender.toUpperCase())` conditions are incorrectly set up.

Here's the corrected version of the code:


package com.sorald;

import java.util.Scanner;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileRead {

    public static String findMatch(Scanner input, String name, String gender) {
        String output = "";
        boolean fileContains = false;
        String fileName = "";
        String fileGender = "";

        try (FileReader reader = new FileReader("names.txt")) {
            while (reader.hasNextLine() && (fileContains == false)) {
                String line = reader.readLine();
                
                // Use try-with-resources or close this "Scanner" in a "finally" clause.
                try (Scanner scanLine = new Scanner(line)) {
                    if (scanLine.toUpperCase().contains(name.toUpperCase())
                            && scanLine.toUpperCase().contains(gender.toUpperCase())) {
                        fileName = scanLine.next();
                        fileGender = scanLine.next();
                        System.out.println("File input = " + fileName + " "
                                + fileGender);
                        fileContains = true;
                        output = line;
                    }
                }
            }

            if (name.equals(fileName.toUpperCase())
                    && gender.equals(fileGender.toUpperCase())) {
                fileContains = true;
                System.out.println("The user input matches the file input.");
                output = line;
            }
        } catch (IOException e) {
            // Handle any I/O exceptions
            e.printStackTrace();
        }

        return output;
    }

    public static void main(String[] args) {
        findMatch(new Scanner("names.txt"), "Randall", "M");
    }
}


### Key Changes:
1. **FileReader**: Used a `try-with-resources` statement to ensure that the file is closed after reading, even if an exception occurs.
2. **Scanner**: Used try-with-resources or close this "Scanner" in a "finally" clause to handle any I/O exceptions.
3. **Error Handling**: Added basic error handling to catch and print stack traces if the `IOException` occurs.

This should resolve the issues with the code.