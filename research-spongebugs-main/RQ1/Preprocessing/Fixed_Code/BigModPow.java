package com.sorald;

import java.math.BigInteger;

public class BigModPow {
    public static void main(String[] args) {
        BigInteger b = BigInteger.valueOf(3L);
        BigInteger e = BigInteger.valueOf(561L);
        BigInteger m = BigInteger.valueOf(560L);
        BigInteger result = b.modPow(e, m);
        System.out.println(result);
    }
}