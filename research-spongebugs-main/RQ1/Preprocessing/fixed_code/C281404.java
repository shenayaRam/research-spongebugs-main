package com.sorald;

public class C281404 {
    // <end issue>

    static int[][] diagonal(int[][] input) {
        final int numRows = input.length;
        final int numColumns = input[0].length;
        int[][] result = new int[numRows][numColumns];

        //this is our mobile index which we will update as we go through 
        //as a result of certain situations
        int rowIndex = 0;
        int columnIndex = 0;
        //the cell we're currently filling in
        int currentRow = 0;
        int currentColumn = 0;
        for(int i = 0; i < numRows; i++) {
            for(int j = 0; j < numColumns; j++) {
                result[currentRow][currentColumn] = input[i][j];
                //if our current row is at the bottom of the grid, we should
                //check whether we should roll to top or come along
                if(currentRow == numRows - 1) {
                    //if we have a wider graph, we want to reset row and
                    //advance the column to cascade
                    if(numRows < numColumns && columnIndex < numColumns - 1 ) {
                        //move current row down a line
                        currentRow = 0;
                        //reset columns to far right
                        currentColumn = ++columnIndex;
                    }
                    //if it's a square graph, we can use rowIndex;
                    else {
                        //move current row down a line
                        currentRow = ++rowIndex;
                        //reset columns to far right
                        currentColumn = numColumns - 1;
                    }
                }
                //check if we've reached left side, happens before the 
                //top right corner is reached
                else if(currentColumn == 0) {
                    //we can advance our column index to the right
                    if(columnIndex < numColumns - 1) {
                        currentRow = rowIndex;                        
                        currentColumn = ++columnIndex;
                    }
                    //we're already far right so move down a row
                    else {
                        currentColumn = columnIndex;
                        currentRow = ++rowIndex;
                    }
                }
                //otherwise we go down and to the left diagonally
                else {
                    currentRow++;
                    currentColumn--;
                }

            }
        }
        return result;
    }
}