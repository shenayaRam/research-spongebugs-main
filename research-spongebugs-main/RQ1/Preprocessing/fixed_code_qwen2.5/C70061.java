package com.sorald;
public class C70061{
private static void max1(int[][] score) {
    for (int i = 0; i < score.length; i++) {
        int max = Integer.MIN_VALUE; // set max to minimum value before starting loop
        for (int j = 0; j < score[i].length; j++)
        {
            if (score[i][j] > max)
                max = score[i][j];
        }
        System.out.println(max + "      ");
    }
}

}