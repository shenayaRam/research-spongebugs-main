package com.sorald;
public class C79816 {
    // Private constructor to hide the implicit public one.
    private C79816() {}

    public static int[] add(int[] array1) {
        // Create a copy of array1 and store it in array2.
        int[] array2 = new int[array1.length];

        for (int i = 0; i < array1.length; i++) {
            array2[i] = array1[i] + 1;
        }

        return array2;
    }
}