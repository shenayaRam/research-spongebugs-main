package com.sorald;

import java.util.Arrays;

public class C296029 {
    private int[][] matrix;
    
    public C296029(int[][] matrix) {
        this.matrix = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            Arrays.fill(matrix[i], 0);
        }
        System.arraycopy(matrix, 0, this.matrix, 0, matrix.length * matrix[0].length);
    }

    public static int[][] trasposeMatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        int[][] trasposedMatrix = new int[n][m];

        for (int x = 0; x < n; x++) {
            for (int y = 0; y < m; y++) {
               trasposedMatrix[x][y] = matrix[y][x];
            }
        }

        return trasposedMatrix;
    }
}