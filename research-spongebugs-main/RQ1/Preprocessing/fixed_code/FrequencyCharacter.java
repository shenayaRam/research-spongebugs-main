package com.sorald;

import java.util.Comparator;

public class FrequencyCharacter implements Comparable<FrequencyCharacter> {
    private int occurrences;
    private char c;

    public FrequencyCharacter(int occurrences, char c) {
        this.occurrences = occurrences;
        this.c = c;
    }

    @Override
    public int compareTo(FrequencyCharacter o) {
        return Integer.compare(occurrences, o.occurrences);
    }
}