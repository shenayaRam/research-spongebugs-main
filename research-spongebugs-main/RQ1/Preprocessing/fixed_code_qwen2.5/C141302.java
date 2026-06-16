package com.sorald;

import java.util.Arrays;

class C141302 {
    private C141302() {
        throw new UnsupportedOperationException("This is a private constructor and should not be used.");
    }

    public static int add(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {
        int result = add(5, 7);
        System.out.println(result); // Output the result
    }
}