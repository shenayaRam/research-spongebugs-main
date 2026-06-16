package com.sorald;
import java.util.Arrays;

public class RemoveZeros {

    public static void main(String[] args) {

        int[] zeroArray = { 0, 1, 0, 2, 0, 3, 0, 4, 0, 5 };

        System.out.println("Original array: " + Arrays.toString(zeroArray));

        int nonZeros = 0;

        for (int i = 0; i < zeroArray.length; i++) {
            if (zeroArray[i] != 0) {
                nonZeros++;
            }
        }

        int[] tempArray = new int[nonZeros];
        int tempIndex = 0;

        for (int j = 0; j < zeroArray.length; j++) {
            if (zeroArray[j] != 0) {
                tempArray[tempIndex] = zeroArray[j];
                tempIndex++;
            }
        }

        zeroArray = tempArray;

        System.out.println("Modified array: " + Arrays.toString(zeroArray));
    }
}

