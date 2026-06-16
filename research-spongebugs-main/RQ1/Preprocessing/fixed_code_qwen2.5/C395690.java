package com.sorald;

public class C395690 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C395690() {}

    public static int ceilDiv(int x, int y) {
        int r = x / y;
        // if the signs are the same and modulo not zero, round up
        if ((x ^ y) >= 0 && (r * y != x)) r++;
        return r;
    }
}