package com.sorald;
public class FourOnes {

    public static boolean solveArrayRecursively(int[][] array) {
        return solveRowsRecursively(array, 0, 0, 0) || solveColumnsRecursively(array, 0, 0, 0);
    }

    public static boolean solveColumnsRecursively(int[][] array, int x, int y, int found) {
        if(found >= 4) {
            // We have 4 consecutive ones
            return true;
        }
        if(x != 0 && x >= array.length) {
            // next column
            return solveColumnsRecursively(array, 0, y + 1, 0);
        }
        if(x >= array.length || y >= array[x].length) {
            // no more columns
            return false;
        }
        if(array[x][y] == 1) {
            // found another 1
            return solveColumnsRecursively(array, x + 1, y, found + 1);
        } else {
            // reset count to 0 as there is a gap in the sequence
            return solveColumnsRecursively(array, x + 1, y, 0);
        }
    }

    public static boolean solveRowsRecursively(int[][] array, int x, int y, int found) {
        if(found >= 4) {
            // We have 4 consecutive ones
            return true;
        }
        if(x >= array.length ) {
            // no more rows
            return false;
        }
        if(y >= array[x].length) {
            // next row
            return solveRowsRecursively(array, x + 1, 0, 0);
        }
        if(array[x][y] == 1) {
            // found another 1
            return solveRowsRecursively(array, x, y + 1, found + 1);
        } else {
            // reset count to 0 as there is a gap in the sequence
            return solveRowsRecursively(array, x, y + 1, 0);
        }
    }

    public static void main(String[] args) {
        System.out.println(solveArrayRecursively(new int[][] {
                new int[] {1, 1, 0, 0},
                new int[] {0, 0, 0, 0},
                new int[] {0, 0, 0, 0},
                new int[] {0, 0, 1, 1}
        }));
        System.out.println(solveArrayRecursively(new int[][] {
                new int[] {1, 1, 0, 0},
                new int[] {0, 0, 0, 0},
                new int[] {1, 1, 1, 1},
                new int[] {0, 0, 1, 1}
        }));
        System.out.println(solveArrayRecursively(new int[][] {
                new int[] {1, 1, 1, 0},
                new int[] {0, 0, 1, 0},
                new int[] {0, 0, 1, 0},
                new int[] {0, 0, 1, 1}
        }));
        System.out.println(solveArrayRecursively(new int[][] {
                new int[] {1, 1, 1, 1},
                new int[] {1, 1, 1, 1},
                new int[] {1, 1, 1, 1},
                new int[] {1, 1, 1, 1}
        }));
        System.out.println(solveArrayRecursively(new int[0][0]));
    }
}

