package com.sorald;

public class C235638 {
    private C235638() {}

    public static void displayStringAlternately(String[] firstString,
            String[] secondString) {
        for (int i = 0; i < firstString.length; i++) {
            System.out.print(firstString[i]);
            System.out.print(secondString[i]);
        }
    }

}