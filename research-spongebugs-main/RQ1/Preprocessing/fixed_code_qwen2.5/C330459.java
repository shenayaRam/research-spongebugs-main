package com.sorald;
public class C330459 {
    private final String[] search;

    /**
     * Initializes the array of search strings.
     *
     * @param search An array of search strings to use for replacement.
     */
    public C330459(String[] search) {
        this.search = search;
    }

    public static String replaceAll(String input, String[] search, String[] replace) {
        return replaceAll(input, search, replace, 0);
    }

    private static String replaceAll(String input, String[] search, String[] replace, int i) {
        if (i == search.length) {
            return input;
        }
        int j = input.indexOf(search[i]);
        if (j == -1) {
            return replaceAll(input, search, replace, i + 1);
        }
        return replaceAll(input.substring(0, j), search, replace, i + 1) +
               replace[i] +
               replaceAll(input.substring(j + search[i].length()), search, replace, i);
    }
}