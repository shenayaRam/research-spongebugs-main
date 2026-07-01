package com.sorald;

public class C107386 {

    private C107386() {
        // Prevent instantiation
    }

    public static int fightMath(int one, int two) {
        if (one < 2 && two < 2) {
            return 0;
        }
        if (one > 1 && two > 1) {
            return 3;
        }
        int n = (one + two) % 2;
        return one < two ? 1 + n : 2 - n;
    }
}