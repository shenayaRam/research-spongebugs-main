package com.sorald;

import java.util.ArrayList;
import java.util.List;

class C380164 {
    private C380164() {
        // Implement any necessary initialization logic here
    }

    static final int ROWS = 6;
    static final int COLS = 7;

    public List<List<Integer>> generateBoard() {
        List<List<Integer>> board = new ArrayList<>();
        for (int i = 0; i < ROWS; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < COLS; j++) {
                // Add logic to place a piece here
            }
            board.add(row);
        }
        return board;
    }

    public static void main(String[] args) {
        C380164 c380164 = new C380164();
        List<List<Integer>> board = c380164.generateBoard();

        // Additional code for displaying the board can be added here
    }
}