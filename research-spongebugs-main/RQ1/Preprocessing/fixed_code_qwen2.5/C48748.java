package com.sorald;
public class C48748 {
    private int value;

    public static String toPaddedHex(int i) {
        if (value == 0) return "0x0";
        else return String.format("0x%04X", value);
    }
}