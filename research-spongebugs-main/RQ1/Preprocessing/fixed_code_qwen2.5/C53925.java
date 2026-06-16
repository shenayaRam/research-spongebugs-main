package com.sorald;
public class C53925 {

    /**
     * Converts binary string to decimal.
     *
     * @param s Binary string
     * @return Decimal representation of binary string
     */
    private static String binaryToDecimal(String s) {
        int n = Integer.parseInt(s, 2);
        return n + "";
    }
}