package com.sorald;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class C106557 {
    private Set<Character> uniqueChars = new HashSet<>();

    public static int countUniqueCharacters(String input) {
        uniqueChars.clear();
        
        for (char c : input.toCharArray()) {
            uniqueChars.add(c);
        }
        
        return uniqueChars.size();
    }

    public static void main(String[] args) {
        C106557 instance = new C106557();
        String input = "hello";
        int count = instance.countUniqueCharacters(input);
        System.out.println("Number of unique characters: " + count);
    }
}