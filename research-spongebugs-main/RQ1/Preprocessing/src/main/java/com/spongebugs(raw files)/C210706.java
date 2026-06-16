package com.sorald;
public class C210706{
public static boolean isPalindrome(String word) {
    if (word.length() == 0) {
        throw new IllegalArgumentException("Word must be non-empty.");
    }
    for (int i = 0; i < (word.length() / 2) + 1; i++) {
        if (word.charAt(i) != word.charAt(word.length() - i - 1)) {
            return false;
        }
    }
    return true;
}

}
