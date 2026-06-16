package com.sorald;

public class C71273 {
    private double base; // Declare a private field for the base value

    public static double myPow(double a, double b) {
        if (b == 0) return 1; // Special case: any non-zero number raised to the power of 0 is 1
        double res = base;
        for (int i = 1; i < b; i++) {
            res *= a;
        }
        return res;
    }

    public C71273(double base) {
        this.base = base; // Initialize the private field with the provided value
    }
}