package com.sorald;

public class ArrayWrapper {
    private final int[] innerArray;

    public ArrayWrapper(int[] values) {
        this.innerArray = values;
    }

    public int getLength() {
        return innerArray.length;
    }
}