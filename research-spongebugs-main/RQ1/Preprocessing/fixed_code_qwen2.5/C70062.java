package com.sorald;

public class C70062 {
    private final int[][] score; // Private instance variable to hold scores

    public static void max1(int[][] score) {
        this.score = score; // Initialize the score array
        for (int i = 0; i < score[0].length; i++) { // Iterate over each row
            int max = score[i][i]; // Assign the first value of the column as max
            for (int j = 0; j < score.length; j++) { // Iterate over each column
                if (score[j][i] > max) { // Check if the current column element is greater than max
                    max = score[j][i]; // Update max to the maximum of the current column and row
                }
            }
            System.out.println(max + "      "); // Print the maximum value for each row
        }
    }
}