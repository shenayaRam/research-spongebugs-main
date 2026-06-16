package com.sorald;

public class C233256 {
    // <end issue>

    private static <T extends Number> Long extractLong(T value) {
        if (value.doubleValue() < Long.MIN_VALUE || value.doubleValue() > Long.MAX_VALUE) {
            throw new NumberFormatException("Conversion from " + value + " to Long will overflow");
        }
        return value.longValue();
    }

}