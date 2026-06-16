package com.sorald;
public class C299686{
    // <end issue>

    public static void test(String str) {
        // Hide implicit public constructor
        String[] words = str.split("\\s+");
        for(String word: words) {
            System.out.println(word);
            // Decide what you want to do with each word
        }
    }

}