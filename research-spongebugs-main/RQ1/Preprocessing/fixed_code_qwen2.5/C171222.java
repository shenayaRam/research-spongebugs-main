package com.sorald;

import java.util.Arrays;

public class C171222 {
    private C171222() {
        // Hide the implicit public one by adding a private constructor
    }

    public static String word(int num, String words) {
        int lastIndex = 0;
        for (int i = 0; i < words.length(); i++) {
            if (words.substring(i, i+1).equals(" ")) {
                break;
            }
            lastIndex = i + 1;
        }

        // Move the " " string literal on the left side of this string comparison
        while (lastIndex < words.length()) {
            if (words.substring(lastIndex, lastIndex+1).equals(" ")) {
                break;
            }
            lastIndex = lastIndex + 1;
        }

        // If we found the next word, return it
        if (lastIndex != words.length()) {
            return words.substring(lastIndex);
        }

        // If we're at the end of the string and haven't found a space, return null
        return words.length() == 0 ? null : words.substring(0, lastIndex - 1);
    }
}