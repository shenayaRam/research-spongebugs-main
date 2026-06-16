package com.sorald;

public class C92864 {

    private static void delayer(long milliseconds) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            // Handle the InterruptedException here, e.g., log it or throw a custom exception.
            System.err.println("Interrupted while sleeping for " + milliseconds + " ms");
            throw new RuntimeException("Sleep interrupted", e);
        }
    }

}