package com.sorald;

public class C401627 {
    // Private constructor to prevent instantiation
    private C401627() {}

    // Public method to check if the string is empty or not
    public static boolean isEmpty(CharSequence str) {
        return str == null || str.length() == 0;
    }
}