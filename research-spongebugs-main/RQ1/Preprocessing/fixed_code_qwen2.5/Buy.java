package com.sorald;

public class Buy {
    private String firstValue;
    private String secondValue;
    private String thirdValue;

    public void buy() {
        if (firstValue == null) {
            throw new IllegalArgumentException("First value is required.");
        }
        if (secondValue == null) {
            throw new IllegalArgumentException("Second value is required.");
        }
        if (thirdValue == null) {
            throw new IllegalArgumentException("Third value is required.");
        }

        // Perform buy logic here
    }
}