package com.sorald;

/**
 * @author Sorald
 */
public class C285422 {
    /**
     * Waits until the specified timestamp.
     *
     * @param timestamp The time to wait in milliseconds.
     * @throws InterruptedException If the thread is interrupted during sleep.
     */
    public static void waitUntil(long timestamp) throws InterruptedException {
        long millis = timestamp - System.currentTimeMillis();
        if (millis <= 0)
            return;

        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}