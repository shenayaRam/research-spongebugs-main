package com.sorald;
public class MyDataLoader implements Runnable {

    String fileName = null;

    public MyDataLoader(String fileName) {
        this.fileName = fileName;
    }

    public void run() {
        //Your logic to parse file and insert the data in DB.
    }
}

