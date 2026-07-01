package com.sorald;

public class C106558 {

    private C106558() {
        // Prevent instantiation
    }

    public static int countUniqueCharacters(String input) {
        String unique = input.replaceAll("(?i)(.)(?=.*?\\1)", "");
        return unique.length();
    }
}