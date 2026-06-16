package com.sorald;

import java.util.Arrays;

public class C263432 {
    private C263432() { }

    public static void searchPhrase(String[] phrase) {
        int[] searchResult = new int[phrase.length];
        String[] alphabet = "abcdefghijklmnopqrstuvwxyz".split("");
        int j = 0;
        for (int i = 0; i < phrase.length; i++) {
            for (int k = 0; k < alphabet.length; k++) {
                if (!phrase[i].toLowerCase().equals(alphabet[k])) {
                    System.out.println("\nLetter " + phrase[i] + " was not found when comparing it to " + alphabet[k]);
                } else {
                    System.out.println("\nLetter " + phrase[i] + " was found when comparing it to " + alphabet[k]);
                    searchResult[j] = i;
                    break;
                }
            }
        }
    }

}