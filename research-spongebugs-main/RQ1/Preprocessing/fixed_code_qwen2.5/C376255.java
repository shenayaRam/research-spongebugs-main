package com.sorald;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class C376255 {
    private double value;

    public C376255(double value) {
        this.value = value;
    }

    public static double round2(double d) {
        return Math.round(d * 100.0);
    }
}