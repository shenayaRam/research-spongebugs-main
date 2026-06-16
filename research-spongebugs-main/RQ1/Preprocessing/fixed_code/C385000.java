package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C385000 {

    public static void convert(int[] array, char[] array1) {
        int length = array.length;
        for (int i = 0; i < length; i++) {
            // this converts a integer into a character
            array1[i] = (char) array[i];
        }
    }

}