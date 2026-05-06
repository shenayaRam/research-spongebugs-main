package com.sorald;
public class SynchronizedIncrement implements Runnable {
    private static int x = 0;
    private Object o = new Object(); // Each new SynchronizedIncrement will create its own new Object.

    public void run() {
        for (int i=0; i<10000; ++i)
            synchronized(o) { // All threads can still interleave and access 'x'.
                ++x;
            }
    }
}

