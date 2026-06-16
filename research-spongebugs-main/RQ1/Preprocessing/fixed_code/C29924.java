package com.sorald;

public class C29924 {
    private C29924() {
        throw new UnsupportedOperationException("Cannot be instantiated.");
    }

    public static double kahanSum(double[] d) {
        double sum = 0.0;
        double c = 0.0;
        for (int i = 0; i < d.length; i++) {
            double y = d[i] - c;
            double t = sum + y;
            c = (t - sum) - y;
            sum = t;
        }
        return sum;
    }
}