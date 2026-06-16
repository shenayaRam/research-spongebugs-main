package com.sorald;
private C242294() {
    throw new UnsupportedOperationException("This class is immutable.");
}

public class C242294 {
// <end issue>
public static short floatToShort(float x) {
    if (x < Short.MIN_VALUE) {
        return Short.MIN_VALUE;
    }
    if (x > Short.MAX_VALUE) {
        return Short.MAX_VALUE;
    }
    return (short) Math.round(x);
}