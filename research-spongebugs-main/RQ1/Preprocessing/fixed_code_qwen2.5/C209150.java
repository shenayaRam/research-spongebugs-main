package com.sorald;

import java.util.regex.Pattern;

class C209150 {
    private C209150() {}

    /**
     * Validates if the given string is a valid chapter number.
     *
     * @param s The string to be validated.
     * @return True if the string is a valid chapter number, false otherwise.
     */
    public static boolean validChapter(String s) {
        return Pattern.matches("^Chapter \\d+: .*", s);
    }
}