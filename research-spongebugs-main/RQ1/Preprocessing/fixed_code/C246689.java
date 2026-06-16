package com.sorald;

import java.util.Comparator;
import java.math.BigInteger;

public class C246689 {

    private C246689() {
        throw new UnsupportedOperationException();
    }

    static <T extends Number & Comparable<T>> int compare(T a, T b) {
        return a.compareTo(b);
    }
}