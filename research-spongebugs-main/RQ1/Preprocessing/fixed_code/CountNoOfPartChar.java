package com.sorald;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;

public class CountNoOfPartChar {

    public static void main(String args[]) {
        
        File file = new File("count.char");

        try (FileWriter fw = new FileWriter(file);
             FileInputStream fis = new FileInputStream(file)) {
            int i;
            char current;

            while ((i = fis.available()) > 0) {
                current = (char)fis.read();
                if (current == 'a') {
                    occurs++;
                }
            }
            System.out.println("The number of particular character repeated is : " + occurs);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}