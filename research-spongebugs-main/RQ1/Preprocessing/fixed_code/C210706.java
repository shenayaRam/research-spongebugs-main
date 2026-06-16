package com.sorald;

public class C210706{
    private C210706() {
        throw new IllegalArgumentException("Word must be non-empty.");
    }

    public static boolean isPalindrome(String word) {
        if (word.length() == 0) {
            return false;
        }
        for (int i = 0; i < (word.length() / 2) + 1; i++) {
            if (word.charAt(i) != word.charAt(word.length() - i - 1)) {
                return false;
            }
        }
        return true;
    }

}