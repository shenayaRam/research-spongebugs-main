package com.sorald;

public class C101110 {
// <end issue>

/**
 * Returns the number of appearances that a string have on another string.
 * 
 * @param source    a string to use as source of the match
 * @param sentence  a string that is a substring of source
 * @return the number of occurrences of sentence on source 
 */
public static int numberOfOccurrences(String source, String sentence) {
    if (source == null || sentence == null) {
        return -1; // Return -1 to indicate invalid input
    }

    if (sentence.isEmpty()) {
        return 0; // Return 0 if the sentence is empty
    }

    if (source.length() < sentence.length()) {
        return 0; // Return 0 if the source string is shorter than the sentence
    }

    int occurrences = 0;
    int i = 0;
    while ((i = source.indexOf(sentence, i)) != -1) {
        occurrences++;
        i++; // Move one character forward to allow overlapping matches
    }

    return occurrences;
}