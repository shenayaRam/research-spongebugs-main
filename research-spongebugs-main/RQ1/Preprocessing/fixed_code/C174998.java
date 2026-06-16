package com.sorald;

public class C174998 {
    // <end issue>

    /**
     * @param a The first string.
     * @param b The second string.
     * @return true if the last four characters of a are equal to the last four characters of b, false otherwise.
     */
    public static boolean test(String a, String b) {
        //Lets assume that the Strings are equal
        return a.substring(a.length() - 4).equals(b.substring(b.length() - 4));
    }
}