package com.sorald;

public class C379203 {

    // Private constructor to enforce encapsulation
    private C379203() {
        // Private constructor code here
    }

    public static int blackjack(int a, int b) {
        // Ensure the values are non-negative
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Both numbers must be non-negative.");
        }
        // Get the minimum and maximum of the two numbers
        int min = Math.min(a, b);
        int max = Math.max(a, b);

        // Check if the maximum value is less than or equal to 21
        return max <= 21 ? max : min;
    }
}