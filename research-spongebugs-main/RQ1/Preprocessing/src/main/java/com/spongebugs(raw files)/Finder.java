package com.sorald;


import java.io.File;

public class Finder {
    public static void main(String... args) {
        File result = findFileInDirectory(new File("C:/"), "Finder.class");
        if (result == null) {
            System.out.println("File not found");
        }else {
            System.out.println(result.getAbsolutePath());
        }

    }
    public static File findFileInDirectory(File dir, String name) {
        File[] children = dir.listFiles();
        if (children==null) return null;

        for(File child : children) {
            if(child.isDirectory()) {
               File result = findFileInDirectory(child, name);
               if (result!=null) return result;
            } else {
                String fileName = child.getName();
                if(name.equals(fileName)) {
                    System.out.println(fileName);
                    return child;
                }
            }
        }
        return null;
    }
}

