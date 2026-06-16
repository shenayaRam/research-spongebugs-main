package com.sorald;
public class C385568 {

    private C385568() { }

    public static int fib(int n) {
        return n == 0 ? 0 : n == 1 ? 1 : fib(n - 1) + fib(n - 2);
    }
}