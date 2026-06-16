package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C388371{

    // Private constructor is not necessary in this case.
    private C388371() {
        // This is intentionally left empty since the class is not meant to be instantiated directly.
    }

    public static boolean isInOrder(String word) {
        char curr;
        char prev = word.charAt(0);
        for (int i = 1; i < word.length(); ++i) {
            curr = word.charAt(i);
            if (curr < prev) {
                return false;
            }
            prev = curr;
        }
        return true;
    }

}