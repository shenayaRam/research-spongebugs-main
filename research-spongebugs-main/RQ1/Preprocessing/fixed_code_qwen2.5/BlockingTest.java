package com.sorald;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class BlockingTest {

    public static void main(String[] args) {
        Thread t = new Thread(new Sleeper());
        t.start();
        System.out.println("Interrupting");
        t.interrupt();
        try {

            t.join();
        } catch (InterruptedException e) {
// <end issue>
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static class Sleeper implements Runnable {
        private final AtomicInteger counter = new AtomicInteger(0);

        @Override
        public void run() {
            try {
                for (int I = 0; I < 120000; I++) {
                    System.out.println(counter.get());
                    counter.incrementAndGet();
                }
                System.out.println("Stopped counting, waiting");
                synchronized (counter) {
                    counter.wait();
                }
            } catch (InterruptedException e) {
// <end issue>
                e.printStackTrace();
            }
        }

    }
}