package com.sorald;

public class C106557 {

    private C106557() {
        // Prevent instantiation
    }

    public static int countUniqueCharacters(String input) {
        String unique = input.replaceAll("(.)(?=.*?\\1)", "");
        return unique.length();
    }
}