package com.sorald;

public class C280467 {
    private C280467() {
        // Private constructor to prevent instantiation from outside this class.
    }

    public static String nReps(String s, int n) {
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < n; j++) {
                str.append(s.charAt(i));
            }
        }
        return str.toString();
    }
}