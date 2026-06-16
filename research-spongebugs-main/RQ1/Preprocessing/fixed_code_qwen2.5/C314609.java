package com.sorald;
import java.util.stream.LongStream;

public class C314609 {
    private C314609() { // Private constructor to enforce immutability
    }

    /**
     * Reverses the digits of an integer.
     *
     * @param val The integer whose digits are to be reversed.
     * @return The reversed integer as a string.
     */
    public static String reverseDigit(int val) {
        return LongStream.of(val).mapToObj(String::valueOf).reverse().toString();
    }
}