package com.sorald;

public class C261316 {
    // <end issue>

    // Fixing the code below:
    private static int belowaverage(double[] ba) {
        double sum = 0;
        double average = 0;
        for (double b : ba) {
            sum += b;
        }
        average = sum / ba.length;

        // Corrected: Initialize count to zero before the loop
        int count = 0;

        // Corrected: Use for-each loop instead of a traditional for-loop
        for (double b : ba) {
            if (b < average) {
                count++;
            }
        }

        return count;
    }
}