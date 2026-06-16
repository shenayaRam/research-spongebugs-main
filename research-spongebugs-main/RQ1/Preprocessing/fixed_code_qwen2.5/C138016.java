package com.sorald;

public class C138016 {
    // <end issue>
    private C138016() throws Exception {}

    public static int[] my(int a, int b) {
        int res[] = new int[4];

        int c = a + b;
        res[0] = c;

        int d = a * b;
        res[1] = d;

        int e = a - b;
        res[2] = e;

        int f = a / b;
        res[3] = f;

        return res;
    }
}