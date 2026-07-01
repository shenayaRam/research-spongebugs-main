package com.sorald;

public class ArrayWrapper {
    private final int[] innerArray;

    public ArrayWrapper(int[] values) {
        this.innerArray = values == null ? new int[0] : values.clone();
    }

    public int[] getInnerArray() {
        return innerArray.clone();
    }
}