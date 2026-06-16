package com.sorald;

public class C282466 {
    public static void main(String[] args) {
        String a = "hello";
        String b = "there";
        System.out.println(collate(a, b));
    }

    public static String collate(String a, String b) throws IllegalArgumentException {
        if (a.length() != b.length()) {
            throw new IllegalArgumentException("Cannot collate strings of unequal size");
        }
        if (a.isEmpty()) {
            return "";
        } else {
            String collate = "";
            StringBuilder result = new StringBuilder();
            char firstCharacterOfA = a.charAt(0);
            char firstCharacterOfB = b.charAt(0);
            result.append(firstCharacterOfA);
            result.append(firstCharacterOfB);
            result.append(collate(a.substring(1), b.substring(1)));
            return result.toString();
        }
    }
}