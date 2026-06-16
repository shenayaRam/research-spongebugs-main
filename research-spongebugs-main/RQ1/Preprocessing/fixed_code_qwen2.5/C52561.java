package com.sorald;

class Latch {
    private static final Object synchObj = new Object();

    public Latch() throws InterruptedException {
        synchronized (synchObj) {
            // This is an important method that should not be called outside of the class
            throw new IllegalArgumentException("Cannot create a Latch instance directly");
        }
    }

    public void awaitZero() throws InterruptedException {
        synchronized (synchObj) {
                synchObj.wait();
        }
    }

    public static void doNotifyAll() {
        synchronized (synchObj) {
                synchObj.notifyAll();
        }
    }
}