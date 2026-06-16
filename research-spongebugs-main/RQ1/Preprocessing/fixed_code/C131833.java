package com.sorald;

import java.util.Arrays;

public class C131833 {
    private C131833() {
        // Private constructor for hiding the default public constructor
    }

    // <end issue>
    static int sum(int ... numbers) {
        int total = 0;
        for (int i = 0; i < numbers.length; i++) {
            total += numbers[i];
        }
        return total;
    }

    public static void main(String[] args) {
        int result = sum(1, 2, 3);
        System.out.println("The sum is: " + result); // Output the sum
    }
}