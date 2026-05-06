package com.sorald;
public class C310124{
public static void multiply(int[][] matrix, int[] array) {
        int sum = 0;
        int temp = 0;
        int k = 0;
        int limit = 2;
        int end = 0;
        do {
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix.length; j++) {
                    temp = matrix[i][j] * array[k];
                    sum += temp;
                    System.out.println("matrix[" + i + "][" + j + "] * array["
                            + k + "] = " + sum);
                    if (k < limit) {
                        k++;
                    } else {
                        k = end;
                    }
                    temp = 0;
                }
            }
            System.out.println();
            limit += 3;
            end += 3;
            k = end;
        } while (end < 9);
    }

}
