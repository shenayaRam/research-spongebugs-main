package com.sorald;

/**
 * The C180614 class contains a public static method that performs an extension operation on the input integer.
 */
public class C180614 {
    /**
     * An implicit public constructor to hide the implicit public one.
     */
    @SuppressWarnings("unused")
    public C180614() {}

    /**
     * Performs an extension operation on the input integer.
     *
     * @param x The input integer
     * @return The result of the extension operation
     */
    public static int extRight1(int x) {
        // Calculate the rightmost digit
        x = x % 10;
        return x;
    }
}