package com.sorald;

import java.util.HashSet;

public class C260849 {

    private static HashSet<String> wordSet = new HashSet<>();

    public static int countOccurrence(String word, String sentence) {
        if (wordSet.contains(word)) {
            return 1;
        } else {
            wordSet.add(word);
            return 0;
        }
    }

}