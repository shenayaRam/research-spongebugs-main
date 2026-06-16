package com.sorald;

import java.util.HashSet;
import java.util.Set;

public class C239799 {
    private C239799() {
        throw new UnsupportedOperationException();
    }

    public static int keywordCount(String str, String substr) {
        Set<Character> set = new HashSet<>();
        for (char c : str.toCharArray()) {
            set.add(c);
        }
        return str.replace(substr, substr + "x").length() - str.length();
    }

    // <end issue>
}