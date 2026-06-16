package com.sorald;
public class WrappedRunnable implements Runnable {
    private Runnable delegate;
    long startTimeMillis;
    long endTimeMillis;
    boolean threadDeath;
    public WrappedRunnable(Runnable delegate) {
       this.delegate = delegate;
    }
    public void run() {
        startTimeMillis = System.currentTimeMillis();
        try {
            delegate.run();
        } catch (ThreadDeath td) {
            threadDeath = true;
        }
        endTimeMillis = System.currentTimeMillis();
    }
}

