package com.sorald;

public class C359364 {

    private static boolean isHorizontalSolved(char[][] spelplan) {
        boolean solved = false;
        for (int y = 1; y < spelplan.length; y++) {
            if ((spelplan[y][0] == spelplan[y][2]) && (spelplan[y][0] == spelplan[y][3]) && (spelplan[y][0] != ' ')) {
                solved = true;
            }
        }
        return solved;
    }

    private static boolean isVerticalSolved(char[][] spelplan) {
        boolean solved = false;
        for (int y = 1; y < spelplan.length; y++) {
            if ((spelplan[0][y] == spelplan[2][y]) && (spelplan[0][y] == spelplan[3][y]) && (spelplan[0][y] != ' ')) {
                solved = true;
            }
        }
        return solved;
    }

    private static boolean isDiagonalSolved(char[][] spelplan) {
        boolean solved = false;
        if ((spelplan[1][1] == spelplan[2][2]) && (spelplan[1][1] == spelplan[3][3]) && (spelplan[1][1] != ' ')) {
            solved = true;
        }

        if ((spelplan[1][3] == spelplan[2][2]) && (spelplan[1][3] == spelplan[3][1]) && (spelplan[1][3] != ' ')) {
            solved = true;
        }

        return solved;
    }
}