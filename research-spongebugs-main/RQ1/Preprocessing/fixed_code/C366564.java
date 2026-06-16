package com.sorald;

public class C366564 {

    // Private constructor
    private C366564() {
        // Implementation for private constructor
    }

    public static double roundHalfDown(double d) {
        // integer portion
        double i = Math.floor(d); // integer portion
        // fractional portion
        double f = d - i; // fractional portion

        // round integer portion based on fractional portion
        return f <= 0.5 ? i : i + 1D;
    }
}