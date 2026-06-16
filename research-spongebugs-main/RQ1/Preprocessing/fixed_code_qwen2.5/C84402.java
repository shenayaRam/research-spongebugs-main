package com.sorald;

public class C84402 {
    private double num;
    
    public C84402(double num) {
        this.num = num;
    }
    

    public static double getDecimal(double num, int n) {
        return ((int) (num * Math.pow(10, (double) n)) % 10) * Math.pow(10, (double) -n);
    }
}