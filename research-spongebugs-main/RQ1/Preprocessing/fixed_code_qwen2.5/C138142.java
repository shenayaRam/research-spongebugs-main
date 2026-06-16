package com.sorald;

import java.io.FileInputStream;
import java.io.IOException;

class C138142 {
    private static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("path/to/file.txt")) {
            String line;
            while ((line = fis.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}