package com.sorald;
public class MatrixTraversal {
  public static void traverse(int[][] matrix) {
    int N = matrix.length;

    for (int startCol = N - 1; startCol > -N; startCol--) {
      int row = 0, col = startCol;
      for (int i = 0; i < N; i++) {
        if (row + i < N && col + i < N && row + i >= 0 && col + i >= 0) {
          System.out.print(matrix[row + i][col + i] + " ");
        }
      }
    }
  }

  public static void main(String[] args) {
    traverse(new int[][] {
        { 1, 2, 3 },
        { 4, 5, 6 },
        { 7, 8, 9 }
    });
  }
}

