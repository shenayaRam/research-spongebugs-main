package com.sorald;
public class C152662{
public static double roundToFraction(double x, long fraction) {
    return (double) Math.round(x * fraction) / fraction;
}

}
