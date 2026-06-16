package com.sorald;


public class MatrixOperation {

    public void summatrix(int[][] matrix) {
        int rows;
        int cols;

        rows = matrix.length;
        cols = matrix[0].length;
        // initialize sums
        for (int i=0; i < rows-1; i++) {
            matrix[i][cols-1] = 0;
        }
        for (int j=0; j < cols-1; j++) {
            matrix[rows-1][j] = 0;
        }

        for (int i=0; i < rows-1; i++) {
            for (int j=0; j < cols-1; j++) {
                matrix[rows-1][j] = matrix[rows-1][j]+matrix[i][j];
                matrix[i][cols-1] = matrix[i][cols-1] + matrix[i][j];
            }
        }


        for (int i=0; i < rows; i++) {
            for (int j=0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println("");
        }
    }
}

