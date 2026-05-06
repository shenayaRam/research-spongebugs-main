package com.sorald;
import java.io.File;
import java.io.FileOutputStream;

public class BytesToFile {

public static void main(String[] args) {

    byte[] demBytes = null; //instead of null, specify your bytes here. 

    File outputFile = new File("LOCATION TO FILE");

    try ( FileOutputStream outputStream = new FileOutputStream(outputFile); ) {

        outputStream.write(demBytes);  //write the bytes and your done. 

    } catch (Exception e) {
        e.printStackTrace();
    }

}

}

