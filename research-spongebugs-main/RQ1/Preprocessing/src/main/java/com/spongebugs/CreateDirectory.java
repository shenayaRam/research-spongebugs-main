package com.sorald;


import java.io.File;

public class CreateDirectory
{
    public static void main(String[] args)
    {   
    File file = new File("D:\\Images");
    if (!file.exists()) {
        if (file.mkdir()) {
            System.out.println("directory created successfully");
        } else {
            System.out.println("directory is not created");
        }
    }

    File files = new File("D:\\Images\\Foreground\\Earrings");
    if (!files.exists()) {
        if (files.mkdirs()) {
            System.out.println("sub directories created successfully");
        } else {
            System.out.println("failed to create sub directories");
        }
    }

    }
}

