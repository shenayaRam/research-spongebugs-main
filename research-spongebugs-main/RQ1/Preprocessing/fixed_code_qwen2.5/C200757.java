package com.sorald;
public class C200757 {
    // <end issue>

    private static int sample1(int i) {
        return i;   // was 'i++', which evaluates to the old i
    }

    private static int sample2(int j) {
        return j + 1;   // was '++j', which evaluates to j after incrementing
    }
}