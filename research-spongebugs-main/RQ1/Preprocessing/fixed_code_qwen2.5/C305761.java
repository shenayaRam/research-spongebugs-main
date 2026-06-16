package com.sorald;

import java.util.stream.Collectors;
import java.util.Set;
import java.util.stream.Stream;

public class C305761 {
    // <end issue>
    public static boolean containsHanScript(String s) {
        return s.chars().anyMatch(Character.UnicodeScript.of);
    }
}