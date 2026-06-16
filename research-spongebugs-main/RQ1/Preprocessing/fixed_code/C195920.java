package com.sorald;
import java.util.regex.Matcher;

/**
 * Checks if a given ISBN is valid.
 */
public class C195920 {

    /**
     */
    private C195920() {
        // Add your implementation here
    }

    /**
     * Checks if a given ISBN is valid.
     *
     * @param s The ISBN string to validate.
     * @return true if the ISBN is valid, false otherwise.
     */
    public static boolean isValidISBN(String s) {
        Matcher matcher = Pattern.compile("^[0-9]{10}$").matcher(s);
        return matcher.matches();
    }
}