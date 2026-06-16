package com.sorald;

import java.util.Random;

public class C28347 {
    private C28347() {
        // Private constructor, do not use it
    }

    static int position(int a) {
        // Calculate the number of trailing zeros in 'a'
        int pos = Integer.numberOfTrailingZeros(a);
        return pos == 32 ? -1 : pos;
    }
}