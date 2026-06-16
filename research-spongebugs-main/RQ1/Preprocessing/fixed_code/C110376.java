package com.sorald;

public class C110376 {
    // <end issue>
    public static String reverse(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        } else {
            return reverse(s.substring(1)) + s.charAt(0);
        }
    }
}