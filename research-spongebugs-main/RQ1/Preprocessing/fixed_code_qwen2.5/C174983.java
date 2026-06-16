package com.sorald;
public class C174983 {
    // <end issue>

    private C174983() {
        // Private constructor to prevent instantiation
    }

    public static boolean test(String a, String b) {
        String endA = a.substring(Math.max(0, a.length() - 4));
        String endB = b.substring(Math.max(0, b.length() - 4));
        return endA.equals(endB);
    }
}


This corrected code fixes the issues by adding a private constructor to hide the implicit public one.