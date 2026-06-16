package com.sorald;

public class C18799 {
    public double price(String odd, double quant, int g) {
        double set = 0;
        if (g == 1) {
            set += 50.03 * quant;
        } else if (g == 2) {
            set += 50.00 * quant;
        } else if (g == 3) {
            set += 86.00 * quant;
        }
        return set;
    }
}