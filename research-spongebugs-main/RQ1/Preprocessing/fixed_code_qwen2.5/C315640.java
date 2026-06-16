package com.sorald;

public class C315640 {
    // Private constructor to prevent implicit public constructor.
    private C315640() {}

    public static Integer[] toIntegerArray(int[] array) {
        Integer[] finalArray = new Integer[array.length];
        for (int i = 0; i < array.length; i++) {
            finalArray[i] = array[i];
        }
        return finalArray;
    }
}