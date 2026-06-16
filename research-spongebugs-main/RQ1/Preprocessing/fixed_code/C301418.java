package com.sorald;

public class C301418 {
    private C301418() {
        // Private constructor to hide the implicit public one.
    }

    // <end issue>
    private static String increment(String str) {
        String base = str.substring(0, 3);
        int val = Integer.parseInt(str.substring(4));
        return String.format("%s%06d", base, val + 1);
    }
}