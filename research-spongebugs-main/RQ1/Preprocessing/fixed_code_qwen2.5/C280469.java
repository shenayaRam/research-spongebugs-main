package com.sorald;

import java.util.*;

class C280469 {
    private C280469() {}

    public static String nRepetitions(String s, int n) {
        String output = "";
        for (int x = 0; x < s.length(); x++) {
            for (int y = 1; y <= n; y++) {
                output += s.charAt(x);
// <end issue>
            }
        }
        return output;
    }

}