package com.sorald;

public class C14039 {
    private double[] w = new Double[n+1];

    public static double getSolution1(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative.");
        }
        
        w[0] = -1d;
        for (int i = 0; i < n; i++) {
            double cosValue = Math.cos(w[i]);
            w[i+1] = w[i] + ((2 / 3 * n) * cosValue);
        }
        
        return w[n];
    }
}