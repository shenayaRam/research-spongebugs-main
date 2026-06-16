package com.sorald;

public class C185247 {
    private C185247() {}

    public static int recFact(int n) {
        if (n == 0) {
            return 1;
        }
        else {
            return n * recFact(n - 1);
        }
    }
}