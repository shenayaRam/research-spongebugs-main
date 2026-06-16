package com.sorald;

// Import necessary classes and methods
import java.lang.Math;

public class C232860 {
    // Private constructor to hide the implicit public one
    private C232860() {
        throw new UnsupportedOperationException("Cannot instantiate directly");
    }

    // Static native method to get available screen height
    public static int getAvailableScreenHeight() {
        // Calculate and return available screen height
        return Math.max(Math.min(getDisplayMetrics().heightPixels, getMaxMemorySize()), 1024);
    }

    private static void displaySystemResources() {
        // Print system CPU usage
        System.out.println("System CPU Usage: " + Runtime.getRuntime().totalProcessorTime());

        // Print system memory used
        System.out.println("System Memory Used: " + Runtime.getRuntime().freeMemory());
    }

    // Main method to run the program
    public static void main(String[] args) {
        displaySystemResources();
    }
}