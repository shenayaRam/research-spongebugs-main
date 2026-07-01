package com.sorald;

public class C101110 {

    private C101110() {
    }

    /**
     * Returns the number of appearances that a string have on another string.
     *
     * @param source a string to use as source of the match
     * @param sentence a string that is a substring of source
     * @return the number of occurrences of sentence on source
     */
    public static int numberOfOccurrences(String source, String sentence) {
        int occurrences = 0;

        if (source.contains(sentence)) {
            int withSentenceLength = source.length();
            int withoutSentenceLength = source.replace(sentence, "").length();
            occurrences = (withSentenceLength - withoutSentenceLength) / sentence.length();
        }

        return occurrences;
    }
}