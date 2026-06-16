package com.sorald;
public class C132599 {
    private String lastChar;

    public static String removeDuplicate(String s) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (!builder.toString().equals("")
                    && (builder.charAt(builder.length() - 1) == s.charAt(i))) {
                builder.deleteCharAt(str.length() - 1);
            } else if (s.charAt(i) != lastChar) {
                builder.append(s.charAt(i));
            }
            lastChar = s.charAt(i);
        }
        return builder.toString();
    }
}