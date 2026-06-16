package com.sorald;

import java.util.Arrays;

class C232626 {
// <start issue>
public static boolean containsAny(String s, String... words) {
    for (String word : words) {
        if (s.contains(word))
            return true;
    }
    return false;
}

// <end issue>
}