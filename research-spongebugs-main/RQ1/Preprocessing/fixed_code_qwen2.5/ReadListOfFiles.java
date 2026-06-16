package com.sorald;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadListOfFiles {

    public static void main(String[] args) {
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream("file1.txt"))) {
            while ((val = bis.read()) != -1) {
                System.out.println((char) val);
            }
        } catch (IOException ex) {
            System.out.println("Error in reading file: " + ex);
        }
    }
}