package com.sorald;

public class C330977 {
    public void printStrings(String a, int b) {
        StringBuilder printString = new StringBuilder();
        for (int i = 0; i < b; i++) {
            printString.append(a).append(" ");
        }

        System.out.println(printString.toString());
    }
}