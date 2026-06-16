package com.sorald;

public class C169273 {
    private static boolean allWordsAreInEachLine(String[] words, String[] lines) {
        boolean found = false;
        for (String line : lines) {
            if (allWordsAreInLine(words, line)) {
                found = true; break;
            }
        }
        return found;
    }

    private static boolean allWordsAreInLine(String[] words, String line) {
        boolean found = false;
        for (String word : words) {
            if (line.contains(word)) {
                found = true;
                break;
            }
        }
        return found;
    }
}