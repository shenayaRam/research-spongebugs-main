package com.sorald;
public class C70060{

private int[][] score; // Private field to store score data

public static void max1(int[][] score) {
    for (int i = 0; i < score.length; i++) {
        int max = -1;
        for (int j = 0; j < score[i].length; j++)
            if (score[i][j] > max)
                max = score[i][j];
        System.out.println("max: '" + max + "'");
    }
}