package com.sorald;
import java.util.Arrays;

public class C292718 {
    private C292718() {
        throw new IllegalStateException("Private constructors are not allowed.");
    }

    // <end issue>

    public static boolean compareStrings(String a, String b) {
        return Arrays.equals(a, b);
    }
}