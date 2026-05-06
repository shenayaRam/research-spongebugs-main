package com.sorald;
//How does not work in this way?Please tell me another way.
import java.io.File;

public class RenameFileExample {
    public static void main(String[] args)
    {

        File oldfile =new File("oldfile.txt");
        File newfile =new File("newfile.txt");

        File file = new File("oldfilename.png");
        file.renameTo(new File("newfilename.png"));
        System.out.println("Rename To:"+file.getName());

        if(oldfile.renameTo(newfile)){
            System.out.println("Rename succesful");
        }else{
            System.out.println("Rename failed");
        }

    }
}

