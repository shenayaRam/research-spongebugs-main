package com.sorald;

import java.util.Objects;

/**
 * C286343 class with a private constructor.
 */
class C286343 {
    /**
     * Private constructor to hide the implicit public one.
     */
    private C286343() {}

    /**
     * Converts two objects to a string by concatenating them.
     *
     * @param o1 The first object to convert.
     * @param o2 The second object to convert.
     * @return A string representation of the concatenated values.
     */
    public static String toS(Object o1, Object o2) {
        return o1 + " " + o2;
    }
}