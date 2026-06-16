package com.sorald;

import java.util.stream.Collectors;

public class C203624 {

    public static String getCollapsed(String inString) {
        return inString.toUpperCase().chars()
                .mapToObj(c -> getRepresentation((char) c, 1))
                .collect(Collectors.joining());
    }

    private static String getRepresentation(char c, int count) {
        if (count == 1) return "" + c;
        else if (count == 2) return "" + c + c;
        else return "" + c + count;
    }

    public static void main(String[] args) {
        System.out.println(getCollapsed("AAAABCCDDDD"));
    }
}