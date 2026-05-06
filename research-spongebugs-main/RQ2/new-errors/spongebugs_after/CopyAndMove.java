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
                if ("01".equals(monthDigit)) monthDigit = "January";
                else if ("02".equals(monthDigit)) monthDigit = "February";
                else if ("03".equals(monthDigit)) monthDigit = "March";
                else if ("04".equals(monthDigit)) monthDigit = "April";
                else if ("05".equals(monthDigit)) monthDigit = "May";
                else if ("06".equals(monthDigit)) monthDigit = "June";
                else if ("07".equals(monthDigit)) monthDigit = "July";
                else if ("08".equals(monthDigit)) monthDigit = "August";
                else if ("09".equals(monthDigit)) monthDigit = "September";
                else if ("10".equals(monthDigit)) monthDigit = "October";
                else if ("11".equals(monthDigit)) monthDigit = "November";
                else if ("12".equals(monthDigit)) monthDigit = "December";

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

