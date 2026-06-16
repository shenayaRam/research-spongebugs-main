package com.sorald;
public class C79817 {
    private int[] array;

    // Private constructor for hiding the implicit public constructor.
    private C79817() {}

    // Static method to increment each element in an integer array.
    public static int[] increment(int[] array) {
        int[] toRet = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            toRet[i] = array[i] + 1;
        }
        return toRet;
    }

    public static void main(String[] args) {
        // Example usage
        int[] originalArray = {1, 2, 3};
        int[] incrementedArray = increment(originalArray);
        System.out.println(Arrays.toString(incrementedArray)); // Output: [2, 3, 4]
    }
}