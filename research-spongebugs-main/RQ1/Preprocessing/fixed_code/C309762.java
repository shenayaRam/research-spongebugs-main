package com.sorald;

public class C309762 {
    public String roundOff(float value) {
        // Use a "double" or "BigDecimal" instead. (BUG, minor)
        double value = value * Math.pow(10, 2);
        
        value = value * 1000;
        
        long temp = Math.round(value);
        double result = (double) temp / 1000.0;
        return "" + result;
    }
}