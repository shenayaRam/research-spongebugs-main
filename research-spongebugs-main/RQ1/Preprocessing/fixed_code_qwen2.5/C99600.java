package com.sorald;

import java.util.Arrays;

public class C99600 {
    private C99600() {
        // Private constructor to enforce encapsulation and prevent instantiation
    }

    public static double mean(double[] array) {
        double peakMean = 0;
        double lowMean = 0;
        for (int i = 0; i < array.length; i++) {
            if ((i + 1) % 4 == 0 || i == 0) {
                peakMean += array[i];
            } else {
                lowMean += array[i];
            }
        }
        peakMean = peakMean / 5;
        lowMean = lowMean / 13;
        return bijective(lowMean, peakMean);
    }

    public static double bijective(double x, double y) {
        double tmp = (y + ((x + 1)/2));
        return x + (tmp * tmp);
    }
}