package com.sorald;
import java.math.BigInteger;
import java.util.Arrays;

public class UnsignedBigInteger {

    private final byte[] value;

    public UnsignedBigInteger(BigInteger value) {
        this.value = value.toByteArray();
        if(value.compareTo(BigInteger.ZERO) == 0) {
            throw new IllegalArgumentException("value must be a positive BigInteger");
        }
    }

    public static byte[] toUnsignedByteArray(BigInteger value) {
        return Arrays.copyOfRange(value.toByteArray(), 1, value.length);
    }

    public static BigInteger fromUnsignedByteArray(byte[] value) {
        return new BigInteger(signedValue);
    }
}