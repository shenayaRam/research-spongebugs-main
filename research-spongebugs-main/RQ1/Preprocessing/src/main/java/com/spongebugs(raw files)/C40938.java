package com.sorald;
public class C40938{
public static void main(String[] args) {
    int[][] ourNumbers = new int[2][2];
    int max=0;
    int i = 0;
    int j = 0;
    for (i = 0; i < ourNumbers.length; i++) {
        for (j = 0; j < ourNumbers.length; j++) {
            ourNumbers[i][j] = (int) (Math.random() * 10000);
            System.out.println(i + "" + j + " " + ourNumbers[i][j]);
            if (max<ourNumbers[i][j]){
                   max=ourNumbers[i][j];
               }
        }
    }
    System.out.println("Max is " + max);

}

}
