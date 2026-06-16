package com.sorald;
import java.util.HashSet;

public class C103418 {
    private final StringBuilder buffer = new StringBuilder();

    public static int countUniqueCharacters(String input) {
        for (int i = 0; i < input.length(); i++) {
            if (!buffer.contains(String.valueOf(input.charAt(i)))) {
                buffer.append(input.charAt(i));
            }
        }
        return buffer.length();
    }

    public static void main(String[] args) {
        C103418 c103418 = new C103418();
        System.out.println(c103418.countUniqueCharacters("abcde"));
    }
}



package com.sorald;

import java.util.HashSet;

public class C103418 {
    private final HashSet<Character> buffer = new HashSet<>();

    public static int countUniqueCharacters(String input) {
        for (int i = 0; i < input.length(); i++) {
            if (!buffer.contains(input.charAt(i))) {
                buffer.add(input.charAt(i));
            }
        }
        return buffer.size();
    }

    public static void main(String[] args) {
        C103418 c103418 = new C103418();
        System.out.println(c103418.countUniqueCharacters("abcde"));
    }
}