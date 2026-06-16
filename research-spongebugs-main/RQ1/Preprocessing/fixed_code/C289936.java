package com.sorald;

public class C289936 {
    private C289936() {}

    public static String addPounds(String s, int x) {
        StringBuilder result = new StringBuilder();

        for (int i = 1; i <= s.length(); i++) {
            if ((i + 1) > s.length() && (i + 1) % x == 0) {
                result.append("#");
            } else if (i % x == 0) {
                result.append(s.charAt(i - 1));
            } else {
                result.append(s.charAt(i - 1));
            }
        }

        return result.toString();
    }
}