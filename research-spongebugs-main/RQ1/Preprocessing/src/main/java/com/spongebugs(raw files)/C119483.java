package com.sorald;
public class C119483{
public static double bitwiseOr(double arg1, double arg2) {
    long long1 = Double.doubleToLongBits(arg1);
    long long2 = Double.doubleToLongBits(arg2);
    return Double.longBitsToDouble(long1 | long2);
}

}
