package com.sorald;

public final class C103388 {

    private C103388() {
        // Prevent instantiation
    }

    public static long countUniqueCharacters(String input) {
        return input.chars()
                .distinct()
                .count();
    }
}