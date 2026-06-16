package com.sorald;

class C101112 {
    private C101112() {}

    public static int numberOfOccurrences(String source, String sentence) {
        return (source.contains(sentence)) ? (source.length() - source.replace(sentence, "").length()) / sentence.length() : 0;
    }
}