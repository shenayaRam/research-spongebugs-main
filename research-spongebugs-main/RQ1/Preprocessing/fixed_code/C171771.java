package com.sorald;

public class C171771 {
    // <end issue>

    /**
     * Replace all whitespace characters with "%20".
     *
     * @param str The input string.
     * @return The modified string with all whitespace replaced by "%20".
     */
    public static String replaceWhitespace(String str) {
        if (str.contains("\\ ")) {
            str = str.replace("\\ ", "%20");
        }
        return str;
    }

    // <end issue>
}