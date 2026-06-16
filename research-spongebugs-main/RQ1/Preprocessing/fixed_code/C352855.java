package com.sorald;

public class C352855 {
    private double num; // Changed to use 'num' to avoid shadowing the implicit private constructor

    public C352855(double num) {
        this.num = num;
    }

    public static double harmonicSum(int i) {
        if (i < 0)
            throw new IllegalArgumentException("i must be positive.");
        if (i == 0)
            return 0;
        return 1.0 / (double)i + harmonicSum(i - 1);
    }
}