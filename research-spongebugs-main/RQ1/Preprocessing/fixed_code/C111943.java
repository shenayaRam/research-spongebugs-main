package com.sorald;

public class C111943 {
    // <end issue>

    private C111943() {
        // Private constructor is not allowed
        throw new UnsupportedOperationException("This constructor is not supported.");
    }

    public static int sumArray(int[][] array, int row) {
        int sum = 0;

        for (int i = 0; i < array[row].length; i++) {
            sum += array[row][i];
        }

        //Keep this line if you want to print it out every time the method is called.
        System.out.println(sum);
        return sum;
    }
}