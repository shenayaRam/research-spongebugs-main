package com.sorald;
public class C367238 {

    public static int addMatrix(int[][] a, int r, int c) {
        if (r == a.length - 1 && c == a[r].length - 1) {
            return a[r][c];
        }
        if (c == a[r].length - 1) {
            return a[r][c] + addMatrix(a, r + 1, 0);
        }
        return a[r][c] + addMatrix(a, r, c + 1);  
    }

}