package com.sorald;

public class C358107 {
    // Private constructor for making it non-public
    private C358107() {}

    public static int max(int a, int b, int c, int d) {
        if (a > b && a > c && a > d)
            return a;
        if (b > c && b > d)
            return b;
        if (c > d)
            return c;
        return d;
    }
}