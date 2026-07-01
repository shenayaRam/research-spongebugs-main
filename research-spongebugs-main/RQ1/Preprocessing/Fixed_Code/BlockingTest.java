package com.sorald;

public class BlockingTest {

    public static void main(String[] args) {
        Thread t = new Thread(new Sleeper());
        t.start();
        System.out.println("interrupting");
        t.interrupt();
        try {
            t.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static class Sleeper implements Runnable {
        private final Object lock = new Object();

        @Override
        public void run() {
            try {
                for (int i = 0; i < 120000; i++) {
                    System.out.println(i);
                }
                System.out.println("Stopped counting, waiting");
                synchronized (lock) {
                    lock.wait();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}