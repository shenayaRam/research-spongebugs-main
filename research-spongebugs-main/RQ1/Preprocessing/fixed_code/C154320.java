package com.sorald;

import java.util.Arrays;

public class C154320 {
    private C154320() {}

    public static double[] add() {
        double[] v = {1, 2, 3, 4, 5, 4};
        double[] w = {5, 4, 3, 3, 1};
        int a = v.length;
        int b = w.length;
        int capacity = Math.max(a, b);
        double[] s = new double[capacity];
        for (int i = 0; i < capacity; i++) {
            s[i] = (i >= a ? 0 : v[i]) + (i >= b ? 0 : w[i]);
        }

        return s;
    }
}