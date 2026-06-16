package com.sorald;

import java.util.function.Supplier;

class C149997 {
    // <start issue>
    private C149997() { }
    // </end issue>

    public static boolean stopAtRange(double number, double current, double accuracy) {
        return Math.abs(current - number) <= accuracy;
    }

    // <end issue>
}