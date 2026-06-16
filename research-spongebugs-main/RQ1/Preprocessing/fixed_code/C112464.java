package com.sorald;

public class C112464 {
    private int[][] SquareBoard;

    public C112464(int[][] SquareBoard) {
        if (SquareBoard == null || SquareBoard.length != 9 || SquareBoard[0].length != 9) {
            throw new IllegalArgumentException("Invalid SquareBoard size.");
        }
        this.SquareBoard = SquareBoard;
    }

    public static boolean checkSquares(int[][] SquareBoard) {
        int i = 0, extraboard = 0;
        for (; i < 9; i++, extraboard = 1 << (SquareBoard[i / 3 * 3 + i % 3] - 1);
            if (extraboard != (1 << 9) - 1) {
                break;
            }
        }
        return i == 9;
    }
}