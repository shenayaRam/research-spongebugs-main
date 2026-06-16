package com.sorald;

import java.util.function.Function;

class C110211 {
    private C110211() {}

    // <end issue>

    public static String convert(int n) {
        return n < 10 ? "0" + n : "" + n;
    }
}