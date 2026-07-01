package com.sorald;

public class C103418 {

    private C103418() {
    }

    public static int countUniqueCharacters(String input) {
        StringBuilder buffer = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);
            if (buffer.indexOf(String.valueOf(currentChar)) == -1) {
                buffer.append(currentChar);
            }
        }
        return buffer.length();
    }
}