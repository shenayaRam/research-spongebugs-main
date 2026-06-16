package com.sorald;

public class C272585 {
    public double divide(int numerator, int denominator) {
        if (denominator == 0) {
            return Double.NaN;
        } else {
            return numerator / denominator;
        }
    }
}