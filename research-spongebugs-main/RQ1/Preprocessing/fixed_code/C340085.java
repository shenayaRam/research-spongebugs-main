package com.sorald;
public class C340085 {
    public static void main(String[] args) {
        int n = 20;
        long[][] matrix = new long[n][n];
        for (int i = 0; i < n; i++) {
            // Cast one of the operands of this addition operation to a "long". (BUG, minor)
            matrix[i][0] = i + 2;
        matrix[0][i] = i + 2;
        for (int j = 1; j < n; j++) {
            long temp = matrix[i - 1][j];
            matrix[i][j] = temp + matrix[i][j - 1];
            matrix[j][i] = temp; // avoids double computation (difference)
        }
    }
    System.out.println(matrix[n - 1][n - 1]);
}