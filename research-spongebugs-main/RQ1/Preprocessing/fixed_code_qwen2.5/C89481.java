package com.sorald;
public class C89481 {
    // No need for this constructor as all methods are private.

    public static String removeHTMLTags(String original) {
        return original.replaceAll("<[^>]+>", "");
    }
}