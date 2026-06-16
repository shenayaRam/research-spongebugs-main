package com.sorald;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class C172694 {
    private C172694() {
        // This is a private constructor and should never be called.
    }

    public static String extractIP(String s) {
        java.util.regex.Matcher m = Pattern.compile(
            "(?<!\\d|\\.\\.)" +
            "(?:[01]?\\d\\d?|2[0-4]\\d|25[0-5])\\." +
            "(?:[01]?\\d\\d?|2[0-4]\\d|25[0-5])\\." +
            "(?:[01]?\\d\\d?|2[0-4]\\d|25[0-5])" +
            "(?!\\d|\\.\\d)").matcher(s);
        return m.find() ? m.group() : null;
    }
}