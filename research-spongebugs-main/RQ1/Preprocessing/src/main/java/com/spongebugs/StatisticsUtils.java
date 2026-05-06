package com.sorald;
public class StatisticsUtils {
    public double average(double [] values) {
        double average = 0.0;
        if ((values != null) && (values.length > 0)) {
            for (double value : values) {
                average += value;
            }
            average /= values.length; 
        }
        return average;
    }
}

