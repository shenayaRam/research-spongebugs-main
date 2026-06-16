package com.sorald;

/**
 * A class to simulate sleep functionality.
 *
 * @author Sorald
 */
class C209343 {
    private int sleepTime; // Private field to store the sleep time in milliseconds

    /**
     * Constructor to initialize the sleep time.
     *
     * @param millis The number of milliseconds to sleep.
     */
    public C209343(int millis) {
        this.sleepTime = millis;
    }

    /**
     * Method to perform sleep.
     *
     * @param millis The number of milliseconds to sleep.
     */
    public void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            // Handle the interruption
        }
    }
}