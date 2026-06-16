package com.sorald;
public class HelloRunnable implements Runnable {
    public void run() {
        while (true) {
            // do ReadQueue() here
        }
    }
    public static void main(String args[]) {
        (new Thread(new HelloRunnable())).start();
    }
}

