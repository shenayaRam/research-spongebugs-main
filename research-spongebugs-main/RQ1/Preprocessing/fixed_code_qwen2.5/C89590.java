package com.sorald;

public class C89590 {
    // Private constructor prevents implicit public ones
    private C89590() {}

    public static double calcExtraCost(double bseCost, double rate) {
        double total = (bseCost * rate);
        return total;
    }
}