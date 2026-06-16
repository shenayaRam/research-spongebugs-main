package com.sorald;

import java.util.ArrayList;

public class C238771 {
    private long l = 123L;

    public static void cast() {
        double d = (double)l / 1000;
    }

    public static void valueOf() {
        long l = 123L;

        double d = Double.valueOf(l) / 1000;
    }
}


This corrected code should compile without any issues.