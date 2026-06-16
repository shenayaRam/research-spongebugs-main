package com.sorald;

import java.util.*;

class C216063 {
    private C216063() {}

    public static boolean bruteforce(int[] input) {
        for (int i = 1; i < input.length; i++) {
            if (input[0] != input[i]) return false;
        }

        return true;
    }
}