package com.sorald;
public class C70062{
public static void max1(int[][] score) {
    for (int i = 0; i < score[0].length; i++) { // i should be your column
        int max = score[0][i];// assign 1st value of the column as max
        for (int j = 0; j < score.length; j++){ // j is your row
            if (score[j][i] > max){ // check the column elements instead of row elements
                max = score[j][i];// get the column values 
            }
        }
        System.out.println(max + "      ");
    }
}

}
