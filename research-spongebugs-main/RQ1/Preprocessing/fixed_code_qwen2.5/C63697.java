package com.sorald;

public class C63697 {

/** Returns the maximum value in the array. */
private static int maximum(int[] array) {
    if (array.length == 0) {
        throw new IllegalArgumentException("The array cannot be empty");
    }
    return maximumRecursive(array, array.length);
}

/** Returns the maximum value in array in the range [0, upperBoundExclusive). */
private static int maximumRecursive(int[] array, int upperBoundExclusive) {
    // We know that upperBoundExclusive cannot be lower than 1, due to the
    // way that this is called. You could add a precondition if you really
    // wanted.
    if (upperBoundExclusive == 1) {
        return array[0];
    }
    int earlierMax = maximumRecursive(array, upperBoundExclusive - 1);
    int topValue = array[upperBoundExclusive - 1];
    return Math.max(topValue, earlierMax);

    // Or if you don't want to use Math.max
    // return earlierMax > topValue ? earlierMax : topValue;
}

public class Solution {
    public static void main(String[] args) {
        try {
            C63697 c = new C63697();
            System.out.println(c.maximum(new int[]{1, 2, 3, 4, 5})); // Should print 5
            System.out.println(c.maximum(new int[]{})); // Should throw IllegalArgumentException
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
}