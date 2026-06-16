package com.sorald;
public class C79296 {
    private int a;

    public C79296(int a) {
        this.a = a;
    }

    public static int gcd(int a, int b) {
        if (b == 0)
            return a;
        else
            return gcd(b, a % b);
    }
}