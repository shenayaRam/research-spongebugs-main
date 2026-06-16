package com.sorald;
public class C309982 {
    public static void main(String[] args) throws InterruptedException {
        final Thread mainThread = Thread.currentThread();

        Thread t = new Thread() {
            public void run() {
                try {
                    Thread.sleep(10000);

                    mainThread.interrupt();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        t.start();

        t.join();
    }
}