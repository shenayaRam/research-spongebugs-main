package com.sorald;

import java.util.Scanner;

public class WaitTest implements Runnable {

    private volatile boolean shutdown = false;

    public static void main(String[] args) {

        WaitTest w = new WaitTest();

        new Thread(w).start();

        System.out.println("Press any key to interrupt");
        Scanner sc = new Scanner(System.in);
        sc.nextLine();

        w.triggerShutDown();
    }

    @Override
    public void run() {
        while (!shutdown) {
            synchronized (this) {
                try {
                    System.out.println("doing some silly things");
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        System.out.println("Server shutdown successfully");
    }

    public synchronized void triggerShutDown() {
        this.shutdown = true;
        notify();
    }
}