package com.sorald;

public class C51043 {

    public static void printFirstHalf(int m, int n) {

        if (m > n) {
            return;
        }

        // Recursive step
        for (int i = 1; i <= m; i++) {
            System.out.print("*");
        }
        System.out.println();
        printFirstHalf(m + 1, n);
    }
}