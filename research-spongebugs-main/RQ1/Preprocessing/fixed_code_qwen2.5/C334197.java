package com.sorald;
import java.util.*;

/**
 * A class to demonstrate the use of recursion to print strings in reverse order.
 */
public class C334197 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C334197() {}

    /**
     * Prints the string in reverse order using recursion.
     *
     * @param s The string to be reversed.
     */
    public static void printBackwards(String s) {
        // Base case: if the string is empty or has only one character, print it directly
        if (s.length() <= 1) {
            System.out.println(s);
            return;
        }

        // Recursive case: reverse the substring and then print the last character
        printBackwards(s.substring(1)) + s.charAt(0);
    }
}