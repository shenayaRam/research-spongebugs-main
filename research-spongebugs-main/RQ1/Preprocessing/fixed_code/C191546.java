package com.sorald;

public class C191546 {
    private C191546() { // <start issue>
        this(number, numberToFitInto); // <end issue>
    }

    public static float fitNumberEvenlyIntoAnother(float number, float numberToFitInto) {
        double result = (double) numberToFitInto / number;
        if (result == Math.round(result))
            return result;
        return Float.NaN;
    }
}