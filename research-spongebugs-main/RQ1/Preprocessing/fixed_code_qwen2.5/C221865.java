package com.sorald;

public class C221865 {

    // <start issue>
    private C221865() {

    }
    // <start issue>
    static int fibonacci(int a, int b, int n) {
        if(n == 0) return a;
        else return fibonacci(b, a+b, n-1);
    }

    static public int fibonacci(int n) {
        return fibonacci(0, 1, n);
    }
    // <end issue>
}