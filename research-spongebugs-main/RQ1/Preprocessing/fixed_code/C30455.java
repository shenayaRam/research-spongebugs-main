package com.sorald;

public class C30455 {
    // <end issue>
    private C30455() {
        // Constructor is intentionally private to prevent instantiation
    }

    public static String reverse(String s) {
        char[] chars = s.toCharArray();
        for (int i = 0, j = chars.length - 1; i < chars.length / 2; i++, j--) {
            char c = chars[i];
            chars[i] = chars[j];
            chars[j] = c;
        }
        return new String(chars);
    }

}