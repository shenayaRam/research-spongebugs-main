package com.sorald;
public class C62502 {
    // Initialize private instance variables if needed
    private int[] integers;

    // Constructor to initialize the array of integers
    public C62502(int[] integers) {
        this.integers = integers;
    }

    public C62502() {
        // Initialize private instance variables if needed
        this.integers = null;
    }

    public static int max(int[] integers) {
        // Check if the array is null or empty
        if (integers == null || integers.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }

        // Initialize the maximum value to the first element of the array
        int max = integers[0];

        // Iterate through the array starting from the second element
        for (int i = 1; i < integers.length; i++) {
            // Update the maximum value if a larger number is found
            max = Math.max(max, integers[i]);
        }

        return max;
    }
}