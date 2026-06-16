package com.sorald;

public class C172666 {
  // <end issue>
  private static int[][] createMatrix(int n) {
    int[][] m = new int[n][n];
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n; j++) {
        m[i][j] = Math.abs(i - j) + 1;
      }
    }
    return m;
  }

}