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
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static class Sleeper implements Runnable {
        private final Object lock = new Object();

        @Override
        public void run() {
            try {
                for (int I = 0; I < 120000; I++) {
                    System.out.println(I);
                }
                System.out.println("Stopped counting, waiting");
                synchronized (lock) {
                    lock.wait();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }   

    }

}

