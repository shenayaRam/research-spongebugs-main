package com.sorald;

public class C388520 {
    private double value;

    public static String roundOff(double num, double acc, String fmt) {
        if (num == 0) return "0"; // Handle edge case where num is zero
        value = num * acc;
        value = Math.ceil(value);
        value = value / acc;
        return String.format(fmt, value);
    }
}