package com.sorald;

public class C337668 {

    // Method to remove all occurrences of badWord from sentenceEntered
    public static void countWord(String sentenceEntered, String badWord) {
        int number = 0;
        
        // Loop through the sentence to find and remove badWord
        while ((number = sentenceEntered.indexOf(badWord, 0)) >= 0) {
            System.out.println(number);
            // Move the index one position forward to allow for overlapping matches
            number = sentenceEntered.indexOf(badWord, number + badWord.length());
        }
    }
}