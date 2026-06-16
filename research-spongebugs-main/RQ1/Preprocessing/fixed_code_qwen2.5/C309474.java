package com.sorald;

public class C309474{

    // Fix the public static double getMaxValue(double[] rain) method by making it private
    private static double getMaxValue(double[] rain) {
        double max = 0;
        for (double i : rain) {
            if (i > max) {
                max = i;
            }
        }
        return max;
    }

    // Additional method to demonstrate the functionality of getMaxValue
    public static void main(String[] args) {
        double[] rain = {1.5, 2.3, 3.7, 4.9};
        System.out.println("Maximum rainfall: " + getMaxValue(rain));
    }
}