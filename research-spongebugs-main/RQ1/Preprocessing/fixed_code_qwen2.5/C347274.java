package com.sorald;

public class C347274 {
    private char[][] tissue; // Change this to use a private or protected field

    // Other methods and constructors can be added here

    // Move the character at position (i, j) to its correct position
    public static void moveTo(char[][] tissue, int i, int j) {
        for (int k = 0; k < tissue.length; k++) {
            for (int l = 0; l < tissue.length; l++) {
                if (tissue[k][l] == ' ') {
                    char temp = tissue[i][j];
                    tissue[i][j] = tissue[k][l];
                    tissue[k][l] = temp;
                    return;
                }
            }
        }
    }
}