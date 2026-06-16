package com.sorald;

import java.util.*;

public class C205357 {
    private C205357() {
        // Private constructor implementation
    }

    public static boolean containsUnordered(String input, String searchFor) {
        char[] characters = searchFor.toCharArray();
        for (char c : characters) {
            if (!input.contains(String.valueOf(c)))
                return false;
        }
        return true;
    }
}