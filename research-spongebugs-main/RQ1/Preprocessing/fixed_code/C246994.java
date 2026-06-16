package com.sorald;

public class C246994 {
    private C246994() {}

    public static int[] convert1dToInt(boolean[] x) {
        int[] y = new int[x.length];

        for (int a = 0; a < x.length; a++) {
            y[a] = x[a] ? 1 : 0;
        }
        return y;
    }
}