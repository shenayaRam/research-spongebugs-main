package com.sorald;
// <end issue>
public class C261242{
    // <start issue>
    private C261242() {
        // Suppressing unused local variable
        throw new UnsupportedOperationException("Cannot be instantiated");
    }
    // <end issue>
    public static String[] splitRaw(String input, String separator) {
        String regex = java.util.regex.Pattern.quote(separator);
        return input.split(regex);
    }
}