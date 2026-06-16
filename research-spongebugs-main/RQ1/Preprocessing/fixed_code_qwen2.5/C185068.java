package com.sorald;

public class C185068 {
    // <end issue>

    private C185068() {
        // Private constructor for hiding the implicit public constructor.
        throw new RuntimeException("Cannot instantiate");
    }

    public static boolean isBeautiful(int n) {
        char targetDigit = String.valueOf(n).toCharArray()[0];
        for (char currentDigit : String.valueOf(n).toCharArray()) {
            if (targetDigit != currentDigit) {
                return false;
            }
        }
        return true;
    }
}