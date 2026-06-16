package com.sorald;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

class Facebook implements Runnable {

    private final Object monitor = new Object();

    public boolean running = false;

    public void startThread() {
        synchronized (monitor) {
            running = true;
            monitor.notifyAll();
        }
    }

    public void stopThread() {
        synchronized (monitor) {
            running = false;
        }
    }

    @Override
    public void run() {
        while(true) {
            try {
                synchronized (monitor) {
                    // Wait until somebody calls startThread()
                    while (!running) {
                        monitor.wait();
                    }
                }

                //HTTP Calls
                Thread.sleep(2000);
            } catch (InterruptedException ie) {
                // Cancel the thread if an exception is caught
                Thread.currentThread().interrupt();
            }
        }
    }

    private static class ConnectionChecker implements Runnable {

        private final Facebook facebook;
        private final Condition condition;

        public ConnectionChecker(Facebook facebook, Condition condition) {
            this.facebook = facebook;
            this.condition = condition;
        }

        @Override
        public void run() {
            while (!facebook.running()) {
                try {
                    // Wait until the connection is available
                    facebook.condition.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}