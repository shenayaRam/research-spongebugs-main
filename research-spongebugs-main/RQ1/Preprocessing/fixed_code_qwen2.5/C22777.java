package com.sorald;

public class C22777 {
    private C22777() {
        // Code for private constructor
    }

    static int removeBit(int x, int i) {
        int mask = ~(-1 << i);
        return (x & mask) | ((x >>> 1) & ~mask);
    }
}