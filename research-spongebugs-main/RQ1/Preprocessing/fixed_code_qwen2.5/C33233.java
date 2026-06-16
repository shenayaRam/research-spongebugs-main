package com.sorald;

import java.util.HashMap;
import java.util.Map;

public class C33233 {
    public int countPairs(String[] words) {
        int isomorphicPairs = 0;
        for (int i = 0; i < words.length; i++) {
            String tmp = new StringBuilder(words[i]);
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].length() == tmp.length()) {
                    int count = 0;
                    for (char c : tmp.toString().toCharArray()) {
                        char originalChar = words[j].charAt(c - 'a');
                        if (originalChar != c) count++;
                    }
                    if (count > 1) isomorphicPairs++;
                }
            }
        }
        return isomorphicPairs;
    }
}