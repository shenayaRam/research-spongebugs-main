package com.sorald;

public class C131338 {
    private C131338() {} // <end issue>

    public static String mirror(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        return s.charAt(0) + mirror(s.substring(1)) + s.charAt(0);
    }
}