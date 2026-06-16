package com.sorald;

public class C146774 {
    // <end issue>
    public static boolean checkForAscendingOrDescendingPart(String txt, int l) {
        for (int i = 0; i <= txt.length() - l; ++i) {
            boolean success = true;
            char c = txt.charAt(i);
            for (int j = 1; j < l; ++j) {
                if (((char) c + j) != txt.charAt(i + j)) {
                    success = false;
                    break;
                }
            }
            if (success) return true;

            success = true;

            for (int j = 1; j < l; ++j) {
                if (((char) c - j) != txt.charAt(i + j)) {
                    success = false;
                    break;
                }
            }
            if (success) return true;
        }
        return false;
    }
}