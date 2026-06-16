package com.sorald;

public class C287774 {
    // <end issue>

    public static String addDelimiter(String str, char delimiter) {
        StringBuilder string = new StringBuilder(str);
        boolean isLetter = false;
        boolean isNumber = false;

        for (int index = 0; index < string.length(); index++) {
            isNumber = isNumber(string.charAt(index));
            if (isLetter && isNumber) {
                //the last char was a letter, and now we have a number
                //so here we adjust the stringbuilder
                string.insert(index, delimiter);
                index++; //We just inserted the delimiter, get past the delimiter
            }
            isLetter = isLetter(string.charAt(index));
        }
        return string.toString();
    }

    public static boolean isLetter(char c) {
        return 'A' <= c && c <= 'Z' || 'a' <= c && c <= 'z';
    }

    public static boolean isNumber(char c) {
        return '0' <= c && c <= '9';
    }
}