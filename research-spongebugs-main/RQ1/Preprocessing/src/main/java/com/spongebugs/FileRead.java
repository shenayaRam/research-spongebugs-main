package com.sorald;


import java.util.Scanner;

public class FileRead {

    public static String findMatch(Scanner input, String name, String gender) {
        String output = "";
        boolean fileContains = false;
        String fileName = "";
        String fileGender = "";
        System.out.println("User input = " + name + " " + gender);
        while (input.hasNextLine() && (fileContains == false)) {
            String line = input.nextLine();
            Scanner scanLine = new Scanner(line);
            if (line.toUpperCase().contains(name.toUpperCase())
                    && line.contains(gender.toUpperCase())) {
                fileName = scanLine.next();
                fileGender = scanLine.next();
                System.out.println("File input = " + fileName + " "
                        + fileGender);
            }

            if (name.equals(fileName.toUpperCase())
                    && gender.equals(fileGender.toUpperCase())) {
                fileContains = true;
                System.out.println("The user input matches the file input.");
                output = line;
            }
        }
        // exit out of while loop
        System.out.println("fileContains no longer is false.");
        System.out.println(output);
        return output;
    }

    public static void main(String[] args) {
        findMatch(new Scanner("names.txt"), "Randall", "M");
    }

}

