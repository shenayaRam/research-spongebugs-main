package com.sorald;
public class C65890 {
    private int rows;
    private int[][] temp;

    public C65890() {
        this.rows = matrix.length;
        this.temp = null;
    }

    public static int[][] reverseColumns(int[][] matrix) {
        int[] temp = null;
        for (int row = 0; row < rows / 2; row++) {
            // Create a temporary array to hold the current column
            temp = matrix[row];
            // Swap the current row with its corresponding column from the end of the matrix
            matrix[row] = matrix[rows - 1 - row];
            matrix[rows - 1 - row] = temp;
        }
        return matrix;
    }
}