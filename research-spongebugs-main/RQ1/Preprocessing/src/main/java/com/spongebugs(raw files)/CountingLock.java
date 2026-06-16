package com.sorald;
public class CountingLock {

    private int counter;

    /**
     * Number of workers
     * 
     * @param n
     */
    public CountingLock(int n) {
        this.counter = n;
    }

    /**
     * Wait until counter == 0
     * @throws InterruptedException 
     */
    public synchronized void waitForAll() throws InterruptedException {
        while(counter > 0) {
            this.wait();
        }
    }

    /**
     * Deduce counter and notify
     */
    public synchronized void unlock() {
        this.counter--;
        this.notify();
    }

}

