package com.sorald;

public class C70047 {

public static int maxCol(int[][] score, int colIndex) {
    private int max;
    
    for(int i = 0 ; i < score.length ; ++i) {
        max = Math.max(max, score[i][colIndex]);
    }
    return max;
}
}