package com.sorald;
public class C333943{
        private static int scanColumn(int[][] array) {
         int result = -1;
         int highest = -1;
// declare and initialize the variable(here you've 'created' it, to then call it on if statement)
         int col = 0;

        for (int row = 0; row < array.length; row++) {
            int temp = 0;
        //declare the variable in the for loop
            for (col = 0; col < array[row].length; col++) {
                // assing current location to temp variable
                temp = temp + array[row][col];
            }

            if (temp > highest) {
             highest = temp;
            result = col;
            }

        }
         return result;
        }

}
