package com.sorald;

public class C280157 {
    public double parse(boolean... bits) {
        double val = (bits[0] ? 1 : 0); // note to check that bits[0] exists
        for (int i = 1; i < bits.length; i++) {
            val += (1.0 / 2 * i) * (bits[i] ? 1 : 0) * Math.pow(2, -1 * i);
        }
        return val;
    }
}