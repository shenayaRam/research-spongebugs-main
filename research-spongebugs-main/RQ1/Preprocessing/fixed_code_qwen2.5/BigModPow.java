package com.sorald;

import java.math.BigInteger;

public class BigModPow {
    public static void main(String[] args) {
        BigInteger b = new BigInteger("3");
        
        BigInteger e = new BigInteger("561");
        
        BigInteger m = new BigInteger("560");
        
        // Calculate the result
        BigInteger result = b.modPow(e, m);
        
        System.out.println(result);
    }
}