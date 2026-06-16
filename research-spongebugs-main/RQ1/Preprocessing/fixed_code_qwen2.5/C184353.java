package com.sorald;

import java.util.Arrays;

public class C184353 {
    // <end issue>

    public static String charCount(String[] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length(); j++) {
                char ch = a[i].charAt(j);
                int charcout = a[i].length();
                return Character.toString(ch) + "" + Integer.toString(charcout) + " ";
            }
        }
        return null;
    }

    public static void main(String[] args) {
        String[] testStringArray = new String[]{"", "a", "b"};
        String result = charCount(testStringArray);
        System.out.println(result); // Example: "a 1 a 2"
    }
}