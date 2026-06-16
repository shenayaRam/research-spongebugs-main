package com.sorald;

public class C149580 {
    private C149580() {}

    public static void numbers(int n) {
        if (n == 0) return;
        else {
            numbers(n - 1);
            System.out.println(n);
            return;
        }
    }
}