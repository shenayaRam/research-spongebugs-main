package com.sorald;
public class HotSpotTest {
    static long count;
    static boolean shouldContinue = true;

    public static void main(String[] args) {
        Thread t = new Thread(new Runnable() {
            public void run() {
                while(shouldContinue) {
                    count++;
                }
            }
        });
        t.start();

        do {
            try {
                Thread.sleep(1000L);
            } catch(InterruptedException ie) {
                System.out.println("stopping at " + count + " iterations");
                shouldContinue = false;
                return;
            }
        } while(count < 999999L);

        try {
            t.join();
        } catch(InterruptedException ie) {}
    }
}