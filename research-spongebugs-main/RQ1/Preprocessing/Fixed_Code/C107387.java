package com.sorald;

public class C107387 {

    private C107387() {
        // Prevent instantiation
    }

    public static int fightMath(int one, int two) {
        if (one / 2 == two / 2) {
            return (one / 2) * 3;
        }
        return 1 + (one + two + one / 2) % 2;
    }
}