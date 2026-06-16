package com.sorald;

public class C127882 {

    // <end issue>
    public static String toBinary(String num) throws NumberFormatException {
        int n = Integer.parseInt(num);
        return Integer.toBinaryString(n);
    }

}