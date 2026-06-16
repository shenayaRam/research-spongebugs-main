package com.sorald;

public class C342495 {
    // Private constructor to protect the package-private method.

    // Method to sum square digits
    public static int sumSquareDigits(int n) {
        // Check if the number is less than 10 and return its square if true.
        if (n < 10) return n * n;

        // Recursively call sumSquareDigits on the integer division of the number by 10,
        // then add the square of the remainder (which is the last digit).
        return ((n % 10) * (n % 10)) + sumSquareDigits(n / 10);
    }
}