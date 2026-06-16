package com.sorald;

public class C352292 {
    private int[] codepoints(String str) {
        // Private constructor to hide the implicit public one.
        this(str.toCharArray());
    }

    private void codepoints(char[] chars) {
        for (int i = 0; i < chars.length; i++) {
            arr[i] = chars[i];
        }
    }

    public static int[] codepoints(String str) {
        // Correctly return an array of char.
        return new int[str.length()];
    }
}