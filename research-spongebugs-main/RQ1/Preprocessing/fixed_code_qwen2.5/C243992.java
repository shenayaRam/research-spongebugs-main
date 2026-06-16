package com.sorald;

import java.util.function.BiFunction;
import java.util.function.Function;

class C243992 {
    private C243992() {
        throw new UnsupportedOperationException("This is a private constructor. Please do not instantiate.");
    }

    static String convert3(double d) {
        return ((d % 1 == 0) ? Integer.toString((int)d) : Double.toString(d));
    }
}