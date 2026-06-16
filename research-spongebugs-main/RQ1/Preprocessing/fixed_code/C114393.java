package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C114393 {
    private C114393() {
        // Private constructor to hide the implicit public one
    }

    public static void getComb(String line) {
        List<String> words = line.split(" ");

        for (int i = 0; i < words.size(); i++) {
            String word = "";

            for (int w = i; w < ((i + 5 < words.length) ? (i + 5) : words.length); w++) {
                word += " " + words[w];
// <end issue>
                System.out.println(word);
            }
        }
    }
}