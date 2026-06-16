package com.sorald;

public class C287391 {
    // <end issue>
    static int factorial(int n) {
        return n == 0 ? 1 : n * factorial(n - 1);
    }
}