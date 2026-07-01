package com.sorald;

public final class C101112 {

    private C101112() {
        // Prevent instantiation
    }

    public static int numberOfOccurrences(String source, String sentence) {
        return source.contains(sentence)
            ? (source.length() - source.replace(sentence, "").length()) / sentence.length()
            : 0;
    }
}