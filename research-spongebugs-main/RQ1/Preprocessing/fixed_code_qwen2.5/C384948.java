package com.sorald;

import java.util.Arrays;

public class C384948 {
    private static final int[] sizeTable = { 9, 99, 999, 9999, 99999, 999999, 9999999,
                                  99999999, 999999999, Integer.MAX_VALUE };

    // Requires positive x
    static int stringSize(int x) {
        for (int i = 0; ; i++) {
            if (x <= sizeTable[i])
                return i + 1;
        }
    }

    public static void main(String[] args) {
        System.out.println("String size: " + stringSize(9)); // Correct code, works as expected
        System.out.println("String size: " + stringSize(99)); // Correct code, works as expected
        System.out.println("String size: " + stringSize(999)); // Correct code, works as expected
        System.out.println("String size: " + stringSize(9999)); // Correct code, works as expected
        System.out.println("String size: " + stringSize(99999)); // Correct code, works as expected
    }
}