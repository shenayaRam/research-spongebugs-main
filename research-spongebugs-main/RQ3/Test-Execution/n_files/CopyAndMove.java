package com.sorald;

import java.io.*;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


public class CopyAndMove {
/**The method copies and moves files in the directory using a Directory Stream
 * and Paths for the directory from which the files are stored into 36 different
 * folders. One for each year 2012-14, and 12 within each year for the corresponding
 * month. 
 * 
 * @param args
 * @throws IOException
 */
public static void main(String[] args) throws IOException {


    try (DirectoryStream<Path> dir = Files.newDirectoryStream(
            Paths.get("C:\\Users\\Documents\\TestBlankFiles"))) {

        for (Path file : dir) { //Loop through each file in the directory
            String name = file.getFileName().toString(); //convert file name to string
            if (!Files.isDirectory(file) && name.length() >= 14) {
                String yearDigit = name.substring(10, 14); //substring for year of file
                String monthDigit = name.substring(5, 8); //substring for month of file
                //The following If statements rename the months from their digit to name.
                if (monthDigit.equals("01")) monthDigit = "January";
                else if (monthDigit.equals("02")) monthDigit = "February";
                else if (monthDigit.equals("03")) monthDigit = "March";
                else if (monthDigit.equals("04")) monthDigit = "April";
                else if (monthDigit.equals("05")) monthDigit = "May";
                else if (monthDigit.equals("06")) monthDigit = "June";
                else if (monthDigit.equals("07")) monthDigit = "July";
                else if (monthDigit.equals("08")) monthDigit = "August";
                else if (monthDigit.equals("09")) monthDigit = "September";
                else if (monthDigit.equals("10")) monthDigit = "October";
                else if (monthDigit.equals("11")) monthDigit = "November";
                else if (monthDigit.equals("12")) monthDigit = "December";

                //Set the destination directory based on year and month.
                Path destDir = Paths.get(
                    "C:\\Users\\Documents\\TestBlankFilesDest\\" + yearDigit + "\\" + monthDigit); 
                //Create the destination directory based on year and month.
                Files.createDirectories(destDir);
                //Move the file to the destination directory based on year and month.
                Files.move(file, destDir.resolve(name));

            }
        }
    }   


  }

}

