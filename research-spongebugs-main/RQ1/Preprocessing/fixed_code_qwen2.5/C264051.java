package com.sorald;

public class C264051 {
    // <end issue>
    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            return gcd(b, a % b);
        }
    }

    public static int pairwisePrimes(int k) {
        int numWays = 0;
        for (int a = 1; a < k; a++) {
            for (int b = a + 1; b < k; b++) {
                for (int c = b + 1; c < k; c++) {
                    if ((a + b + c == k) && gcd(a, b) == 1 && gcd(a, c) == 1 && gcd(b, c) == 1) {
                        System.out.println("" + a + "+" + b + "+" + c);
                        numWays++;
                    }
                }
            }
        }
        return numWays;
    }
}