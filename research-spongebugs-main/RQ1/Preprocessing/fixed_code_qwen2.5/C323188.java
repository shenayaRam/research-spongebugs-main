package com.sorald;

public class C323188 {

    public static int indexOfFirstVowel(String aString) {
        for (int i = 0; i < aString.length(); i++) {
            char c = aString.charAt(i);

            if ((c > 64) & ((0x110411101104111L & (1L << (c - 65))) > 0)) {
                return i;
            }
        }

        return -1;
    }
}