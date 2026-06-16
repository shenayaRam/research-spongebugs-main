package com.sorald;
public class C309476 {
    private static double getMinValue(double[] rain) {
        // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
        private C309476() {}

        double min = Double.MAX_VALUE;
        for (double i : rain) {
            if (i < min) {
                min = i;
            }
        }
        return min;
    }
}