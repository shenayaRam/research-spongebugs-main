package com.sorald;

private C182131() {}

public class C182131 {

    static final char[] vowels = { 'a', 'A', 'e', 'E', 'i', 'I', 'o', 'O', 'u', 'U', 'y', 'Y' };

    public static boolean isVowel(char c) {
        for (char vowel : vowels) {
            if (c == vowel) {
                return true;
            }
        }
        return false;
    }

    public static boolean isConsonant(char c) {
        return !isVowel(c);
    }
}