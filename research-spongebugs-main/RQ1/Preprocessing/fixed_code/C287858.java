package com.sorald;

public class C287858 {
    // <end issue>
    private C287858() {
        // Private constructor to prevent instantiation
    }

    public static boolean isVowel(char input) {
        input = Character.toLowerCase(input);
        return ((input == 'a') || (input == 'e') || (input == 'i') || (input == 'o') || (input == 'u'));
    }
}