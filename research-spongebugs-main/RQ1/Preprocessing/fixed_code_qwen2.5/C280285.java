package com.sorald;

import java.util.concurrent.TimeUnit;

class MyProcess extends Thread {
    public void run() {
        try {
            System.out.println("MyProcess starts");
            for (int i = 0; i < 5; i++) {
                try {
                    System.out.println("MyProcess sleeps");
                    TimeUnit.SECONDS.sleep(1000);
                } catch (InterruptedException e) {
// <end issue>
                    e.printStackTrace();
                }
            }
        } finally {
            System.out.println("MyProcess finishes");
        }
    }
}