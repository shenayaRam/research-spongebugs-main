package com.sorald;

public class C25634 {
    private C25634() {}

    public static float[] toFloats(Float[] floats) {
        float[] rv = new float[floats.length];
        for (int i=0; i < floats.length; i++) rv[i] = (float) floats[i];
        return rv;
    }
}