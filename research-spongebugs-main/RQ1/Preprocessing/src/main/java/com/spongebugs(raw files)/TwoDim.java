package com.sorald;
public class TwoDim {
    public static void main (String[] args) {

    int[][] ExampleArray = new int [3][2];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 2; j++){
                ExampleArray[i][j] = i * j;
                System.out.print(j + "  ");
            }   
        System.out.println();
        }
    }
}

