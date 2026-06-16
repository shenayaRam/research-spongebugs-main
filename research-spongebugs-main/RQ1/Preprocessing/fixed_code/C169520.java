package com.sorald;

import java.util.*;

public class C169520 {
    private static final int N = 26;
    private static StringBuilder[] sbs = new StringBuilder[N];

    public String getUnicChars(String first, String second) {
        for (int i = 0; i < first.length(); i++) {
            if (!second.contains(first.charAt(i))) {
                sbs[first.charAt(i) - 'a'].append(first.charAt(i));
            }
        }

        return new StringBuilder().append(sbs[0]).append(sbs[1]);
    }

    public String yourMethod(String firstString, String secondString) {            
        return getUnicChars(firstString, secondString) + getUnicChars(secondString, firstString);
    }

    public static void main(String[] args) {
        // Example usage
        System.out.println(yourMethod("abc", "abd"));
        System.out.println(yourMethod("abc", "def"));
    }
}