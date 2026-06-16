package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C51979 {
    private static double normalize(double min, double max, double value) {
        return (value - min) / (max - min);
    }

    // Corrected code
    private C51979() {
    }
}