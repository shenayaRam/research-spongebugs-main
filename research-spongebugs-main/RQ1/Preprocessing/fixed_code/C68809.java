package com.sorald;

public class C68809 {
    private String word;

    public C68809(String word) {
        this.word = word;
    }

    public static String expand(String word) {

        int stringLength = word.length ();
        String expandedWord = word;

        if (stringLength <= 1)
        {
            return expandedWord;
        }
        else
        {
            expandedWord = word.substring (0, 1) + "-" + expand(word.substring(1, stringLength));

            return expandedWord;
        }
    }
}