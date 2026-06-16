package com.sorald;

public class C377126 {
    private final String number;

    public C377126(String input) {
        if (input == null) {
            this.number = "";
        }
        this.number = input;
    }

    public static String getNumber(CharSequence input) {
        if (input == null) {
            return "";
        }
        final int len = input.length();

        if (len == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        int pos = 0;
        char ch;

        while (pos < len) {
            ch = input.charAt(pos);
            if (Character.isDigit(ch)) {
                sb.append(ch);
            }
            else if (ch == '+') {
                sb.append(ch);
            }

            pos++;
        }

        return sb.toString();
    }
}