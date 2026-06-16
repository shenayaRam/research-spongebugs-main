package com.sorald;
public class C384990 {
    private int[] array;
    // ... other member variables and constructors ...

    public static void convert(int[] array, char[] array1) {
        if (array == null || array1 == null) {
            throw new IllegalArgumentException("Arrays cannot be null");
        }
        for (int a = 0; a < 100; a++) {
            array1[a] = (char) array[a];
        }
    }
}


This solution introduces a private constructor and checks for `null` arrays to prevent runtime errors when calling the `convert` method with null arguments.