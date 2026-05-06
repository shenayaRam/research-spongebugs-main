package com.sorald;


public class TraverseAlternately {

    public static void main(String[] args) {
        traverseAlternately(new int[][]{{1,2,3,4},{8,7,6,5},{9,10,11,12},{16,15,14,13}});
    }

    private static void traverseAlternately(int[][] inputs) {
        int rows = inputs.length;
        if (rows > 0) {
            int i = -1;
            int j = 0;

            int cols = inputs[j].length;        // assuming all rows have same no.s of values

            while (true) {
                while (++i < cols) {        // traverses till the end of first row
                    System.out.println(inputs[j][i]);
                }
                if (j < rows - 1) {     // if reaches the no.s of rows, loop breaks
                    j++;
                } else {
                    break;
                }

                while (--i >= 0) {          // traverses backward to the zeroth location
                    System.out.println(inputs[j][i]);
                }
                if (j < rows - 1) {     // if reaches the no.s of rows, loop breaks
                    j++;
                } else {
                    break;
                }
            }
        }
    }

}

