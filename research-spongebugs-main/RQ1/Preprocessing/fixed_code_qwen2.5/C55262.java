package com.sorald;
public class C55262 {

    private C55262() {
        throw new IllegalStateException("This is an immutable instance.");
    }

    public static boolean match(String text, String query) {
        text = text.toLowerCase();
        query = query.toLowerCase();

        String noSpaces = text.replaceAll(" ", "");
        String[] tWords = text.split(" ");

        if (text.startsWith(query)) || noSpaces.startsWith(query)) {
            return true;
        }

        for (int i = 0; i < tWords.length; i++) {
            if (tWords[i].startsWith(query)) {
                return true;
            }
        }

        return false;
    }
}