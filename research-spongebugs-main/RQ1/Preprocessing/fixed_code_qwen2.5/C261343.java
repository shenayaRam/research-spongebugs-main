package com.sorald;

public class C261343 {
    private static String transformName(String in) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0, len = in.length(); i < len; i++) {
            char ch = in.charAt(i);
            if (ch == 'A') {
                // Add code to check if the next character is not an uppercase letter
                if (i + 1 < len && !Character.isUpperCase(in.charAt(i + 1))) {
                    sb.append(in.charAt(i + 1));
                    i++;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}