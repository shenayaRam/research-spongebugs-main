package com.sorald;

public class C111492 {
    // <end issue>
    public static double power2(int n, int x, int xOriginal) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 1 / power2(n * -1, x, x);
        }
        if (n <= 1) {
            return x;
        }
        return power2(n - 1, x * xOriginal, xOriginal);
    }
}