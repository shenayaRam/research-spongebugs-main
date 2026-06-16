package com.sorald;

public class C334555 {
    // Private constructor to hide the implicit public one.
    private C334555() {}

    // Method to grid characters on a 2D array
    public static void grid(char[][] array, int percentOfChar) {
        // Calculate the number of characters to place
        int charsToPlace = (int) (percentOfChar * array.length * array.length / 100.0);
        
        // Loop until all characters are placed
        while (charsToPlace > 0) {
            // Generate a random row and column
            int row = (int) (Math.random() * array.length);
            int column = (int) (Math.random() * array.length);

            // If the current cell is already occupied, try again
            while (array[row][column] != 'A') {
                // Try again with a new random position
                row = (int) (Math.random() * array.length);
                column = (int) (Math.random() * array.length);
            }

            // Place the character A and decrement the count of chars to place
            array[row][column] = 'A';
            charsToPlace--;
            System.out.print(array[row][column] + "  ");
        }
        
        // Print a newline after placing all characters
        System.out.println();
    }
}