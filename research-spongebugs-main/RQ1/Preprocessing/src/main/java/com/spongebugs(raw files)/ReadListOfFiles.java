package com.sorald;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadListOfFiles {

    public static void main(String[] args) {
        try {
            File[] listOfFiles = {
                new File("file1.txt"),
                new File("file2.dat")
            };

            int val;
            for (File file : listOfFiles) {
                FileInputStream fis = null;
                BufferedInputStream bis = null;

                try {
                    fis = new FileInputStream(file);
                    bis = new BufferedInputStream(fis);
                    // When end of file is found in file -1 will be returned and loop will terminate.
                    while ((val = bis.read()) != -1) {
                        System.out.println((char) val);
                    }
                } catch (IOException ex) {
                    System.out.println("Error in reading " + file + " file : " + ex);
                } finally {
                    if (fis != null) {
                        fis.close();
                    }
                    if (bis != null) {
                        bis.close();
                    }
                }
            }
        } catch (Exception ex) {
            System.out.println("Error : " + ex);
        }
    }
}

