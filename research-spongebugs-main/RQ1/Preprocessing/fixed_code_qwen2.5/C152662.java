package com.sorald;

import java.math.BigDecimal;

class C152662 {
    private static final BigDecimal FRACTION = new BigDecimal("0.2");

    public static double roundToFraction(double x, long fraction) {
        return (double) Math.round(x * fraction) / fraction;
    }
}