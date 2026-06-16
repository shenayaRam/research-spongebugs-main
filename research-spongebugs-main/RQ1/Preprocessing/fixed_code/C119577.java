package com.sorald;

import java.util.*;

class C119577 {
    private C119577() {}

    public static boolean solveArrayRecursively(int[][] array) {
        return solveRecursively(array, 0, 0, 0, 0);
    }

    public static boolean solveRecursively(int[][] array, int x, int y, int foundX, int foundY) {
        if(foundX >= 4 || foundY >= 4) {
            return true;
        }
        if(x >= array.length || y >= array[x].length) {
            return false;
        }
        if(array[x][y] == 1) {
            return solveRecursively(array, x + 1, y, foundX + 1, 1)
                    || solveRecursively(array, x, y + 1, 1, foundY + 1);
        } else {
            return solveRecursively(array, x + 1, y, 0, 0)
                    || solveRecursively(array, x, y + 1, 0, 0);
        }
    }
}