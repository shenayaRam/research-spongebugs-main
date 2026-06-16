package com.sorald;

public class C93026 {

    private C93026() {
        // Private constructor is intentionally made private.
    }

    public static boolean checkWord() {
        String randomString = "BFEABLDEG";
        String word = "LABEL";
        for (int i = 0; i < word.length(); i++) {
            if (randomString.indexOf(word.charAt(i)) == -1) {
                return false;
            }
        }
        return true;
    }
}