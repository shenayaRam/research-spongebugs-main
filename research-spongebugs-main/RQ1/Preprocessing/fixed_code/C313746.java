package com.sorald;

public class C313746 {

    private static int[] MASKS = new int[31];
    static {
        for (int i = 0; i < MASKS.length; i++)
            MASKS[i] = (MASKS[i - 1] << 1) + 1;
    }
}