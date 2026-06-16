package com.sorald;

public class C70111 {
    public static double eThree(double x, long n) {
        return eThreeRec(x, n, 1);
    }

    public static double eThreeRec(double x, long n, long i) {
        if (i == 1) return 1;
        else {
            return 1 + (x / i) * eThreeRec(x, n, i + 1);
        }
    }
}