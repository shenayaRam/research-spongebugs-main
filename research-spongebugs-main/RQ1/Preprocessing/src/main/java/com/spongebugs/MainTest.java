package com.sorald;

import java.io.File;
import java.util.LinkedList;

public class MainTest {

    public static void main(String[] args){
        System.out.print("Starting");
        try
        {
            File f = new File("TestStuff.txt");
            f.createNewFile();
            ProcessBuilder pb = new ProcessBuilder();
            LinkedList<String> cmds = new LinkedList<String>();
            cmds.add("notepad");
            cmds.add("TestStuff.txt");
            pb.command(cmds);
            Process p = pb.start();
            p.waitFor();
        }
        catch (Exception e) {

        }
    }   
}

