package com.sorald;

public class C158803 {
    private C158803() {
        // Implementation of a private constructor.
    }

    public static int[] find(int[][] a, int val) {
        for(int i = 0; i < a.length; ++i) {
            for(int j = 0; j < a[i].length; ++j) {
                if(a[i][j] == val) {
                    return new int[] {i, j};
                }
            }
        }
        return null;
    }
}