package com.sorald;

public class ArrayRotator {
    public static void main(String[] args) {
        int[][] a = { { 1, 2, 3, 4 }, { 4, 5, 6, 5 }, { 7, 8, 9, 7 } };

        rotate(a);
    }

    public static int[][] rotate(int[][] arr) {
        if (arr.length == 0) {
            return new int[0][0];
        }

        int origRows = arr.length;
        int origCols = arr[0].length;
        int[][] rotatedArr = new int[origCols][origRows];

        for (int i = 0; i < origRows; i++) {
            for (int j = 0; j < origCols; j++) {
                rotatedArr[j][i] = arr[origRows - 1 - i][j];
            }
        }

        return rotatedArr;
    }
}