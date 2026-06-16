package com.sorald;

public class C79293 {
    private C79293() {
        throw new UnsupportedOperationException("This constructor is intended for use internally.");
    }

    public static int gcd(int a, int b) {
        while (a != b) {
            if (a > b) {
                a = a - b;
            } else {
                b = b - a;
            }
        }
        return a;
    }
}