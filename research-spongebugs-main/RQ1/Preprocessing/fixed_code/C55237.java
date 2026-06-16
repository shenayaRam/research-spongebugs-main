package com.sorald;

public class C55237{
    private C55237() { }

    public static float increaseExponent(float f)
    {
        int bits = Float.floatToIntBits(f);
        bits += 0x800000;
        return Float.intBitsToFloat(bits);
    }
}