package com.sorald;

public class C365667 {

    /**
     * Reverses each word in the array.
     *
     * @param words The input array of words to be reversed.
     * @return A new array containing the reversed words.
     */
    public static String[] reverseString(String[] words) {
        String[] t = new String[words.length];

        for (int i = 0; i < words.length; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = words[i].length() - 1; j >= 0; j--) {
                sb.append(words[i].charAt(j));
            }
            t[i] = sb.toString();
        }

        return t;
    }
}