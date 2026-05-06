package com.sorald;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CreateFileFromList {
    public static void main(String[] args) throws IOException {
        List<String> list = new ArrayList<String>();
        list.add("This is line 1.");
        list.add("This is line 2.");
        list.add("This is line 3.");
        File f = new File ("C:\\temp\\Sample.txt");
        if (!f.exists()) {
            f.createNewFile();
        }
        FileWriter fw = new FileWriter(f.getAbsoluteFile());
        BufferedWriter bw = new BufferedWriter(fw);

        for(String s : list) {
            bw.write(s + System.getProperty("line.separator")); 
        }
        bw.close();
    }
}

