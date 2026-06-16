package com.sorald;

public class C70114 {
    private double eThree(double x, long n) {
        return eThreeRec(x, n, 1);
    }

    private static double eThreeRec(double x, long n, long i) {
        if (i >= n) {
            return 1.0;
        } else {
            return 1.0 + (x / i) * eThreeRec(x, n, i + 1);
        }
    }
}