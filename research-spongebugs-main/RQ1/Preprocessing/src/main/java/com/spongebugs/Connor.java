package com.sorald;
public class Connor extends Thread {

    private static Connor runner1 = new Connor();
    private static Connor runner2 = new Connor();

    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Hello " + i);

            // wake up another thread to come out from wait state
            if (runner1 == this) {
                // wake up runner2
                synchronized (runner2) {
                    runner2.notify();
                }
            } else {
                // wake up runner1
                synchronized (runner1) {
                    runner1.notify();
                }
            }

            synchronized (this) {
                try {
                    // say current thread to wait until notify by another thread
                    this.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        runner1.start();
        runner2.start();
    }
}

