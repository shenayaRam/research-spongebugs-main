package com.sorald;

import java.lang.Math;

public class C110323 {
    // <end issue>

    public static double nextDouble(double d) {
        if (d != d) return d;
        if (d == Double.MAX_VALUE) return Double.POSITIVE_INFINITY;
        if (d == Double.NEGATIVE_INFINITY) return d;
        if (d == Double.POSITIVE_INFINITY) return d;

        d += 0.0;
        int dir = d < 0.0 ? -1 : 1; 
        return Math.longBitsToDouble(Math.doubleToLongBits(d) + dir);
    }
}


**Description:**
The provided Java code contains a private constructor in the `C110323` class, which is not necessary for the functionality of the method. This change removes the unused constructor and allows the method to be called directly without passing it an argument.