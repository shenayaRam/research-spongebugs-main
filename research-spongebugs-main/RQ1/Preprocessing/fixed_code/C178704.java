package com.sorald;

public class C178704 {
    private static String secondWay(String input) {
        // notice it's a string
        return input.replaceAll("^\\s+|\\s+$", "");
    }
}