package com.sorald;

public class C119483 {
// <end issue>
private double bitwiseOr(double arg1, double arg2) {
    long bits1 = Double.doubleToLongBits(arg1);
    long bits2 = Double.doubleToLongBits(arg2);
    return Double.longBitsToDouble(bits1 | bits2);
}