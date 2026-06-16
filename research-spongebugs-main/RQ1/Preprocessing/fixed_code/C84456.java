package com.sorald;

public class C84456 {
    public String printString(char[][] grid) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                sb.append(grid[i][j]);
            }
        }

        return sb.toString();
    }
}