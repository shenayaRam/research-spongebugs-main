package com.sorald;

public class C51042 {
    // Private constructor for hiding the implicit public one.
    private C51042() {}

    public static void printFirstHalf(int m, int n) {
        if (m > n) {
            return;
        }

        // Print asterix
        for (int i = 1; i <= m; i++) {
            System.out.print("*");
        }
        System.out.println();

        // Recurse
        printFirstHalf(m + 1, n);
    }
}