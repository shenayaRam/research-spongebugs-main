package com.sorald;

import java.util.Arrays;

public class C146913 {
private int[] check;

// <end issue>
public static void findRepeats(int[][] num, int size) {
    // Set to number
    int findNum = num[row][col];
    // Cycle array to set next number
    if(col < num[0].length-1)
        col++;
    else
        {
            row++;      // Go to next row if no more columns
            col = 0;    // Reset column number
        }
    // Loop through whole array to find repeats
    for(int i = row; i < num.length; i++)
    {
        for(int j = col; j < num[i].length; j++)
        {
            if(num[i][j] == findNum) {
                total++;
                 // Cycle array to set next number
                      if(col < num[0].length-1)
                          col++;
                      else
                      {
                           row++;      //Go to next row if no more columns
                           col = 0;    //Reset column number
                      }
                      if(row < num.length - 1 && col < num[0].length -1)
                         num[i][j] = num[row][col];
            }
        }

        //Display total repeats
        System.out.println("Number " + findNum + " appears " + total + " times.");
        total = 1;
    }
}

public class Main {
    public static void main(String[] args) {
        int[][] num = {{1,2,3}, {4,5,6}, {7,8,9}};
        int size = num.length;

        findRepeats(num, size);
    }
}