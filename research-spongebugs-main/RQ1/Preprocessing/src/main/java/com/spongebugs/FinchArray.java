package com.sorald;
import java.util.Arrays;

public class FinchArray {

    public static void main(final String[] args) {
        int[][] array = new int[3][10]; // initializing the array

        for(int i = 0; i < array.length; i++) { // outer for loop loops over first dimension
            int n = 25; // initializing the counter from 25 to 250
            for(int j = 0; j < array[i].length; j++) { // inner for loop loops over second dimension
                array[i][j] = n; // access the slots with the two indices i and j and give them the value of n
                n += 25;
            }
            n = 25; // reset n to 25 after finishing the inner for loop
        }

        System.out.println(Arrays.deepToString(array));
    }

}

