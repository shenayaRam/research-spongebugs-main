package com.sorald;
public class C27564 {
// <end issue>
    private static double computePositiveSum(double[] num) {
        double sum = 0.0;
        for(double d : num) {
            if(d > 0) {
                sum += d;
            }
        }
        return sum;

    }

}