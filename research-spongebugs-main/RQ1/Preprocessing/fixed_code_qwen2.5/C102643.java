package com.sorald;

import java.util.AbstractMap.SimpleEntry;
import java.util.HashMap;

public class C102643 {
    private C102643() {
        throw new AssertionError("The class should not be instantiated directly.");
    }

    public static int compare(long x, long y) {
        return (x < y) ? -1 : ((x == y) ? 0 : 1);
    }
}