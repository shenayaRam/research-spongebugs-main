package com.sorald;

import java.util.HashSet;
import java.util.Set;

public class C106558 {
    // <start issue>
    private C106558() {

    }
    // <end issue>

    public static int countUniqueCharacters(String input) {
        String unique = input.replaceAll("(?i)(.)(?=.*?\\1)", "");
        return unique.length();
    }

}