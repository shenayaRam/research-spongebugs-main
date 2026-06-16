package com.sorald;
public class C70047{
public static int maxCol(int [][] score, int colIndex) {
    int max = score[0][colIndex];
    for(int i = 0 ; i < score.length ; ++i) {
        max = Math.max(max, score[i][colIndex]);
    }
    return max;
}

}
