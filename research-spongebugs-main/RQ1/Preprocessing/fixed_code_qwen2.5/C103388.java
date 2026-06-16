package com.sorald;

import java.util.HashSet;
import java.util.Set;

public class C103388 {
    private Set<Character> uniqueChars = new HashSet<>();

    public static long countUniqueCharacters(String input) {
        for (char c : input.toCharArray()) {
            uniqueChars.add(c);
        }
        return uniqueChars.size();
    }

}