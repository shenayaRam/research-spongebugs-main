package com.sorald;

public class C156256 {
    public static void main(String[] args) {
        int[][] grid = anyGrid(8, 13);
        // <end issue>
    }

    private static int[][] anyGrid(int rows, int cols) {
        int[][] grid = new int[rows][cols];
        int row = 0;
        for (int col = 0; col - row < cols; col++) {
            setBit(grid, r, col - r--);
        }
        if (row < rows - 1) row++;
    }

    private static void setBit(int[][] grid, int row, int col) {
        int vInd = calcVerticalIndicator(grid, row, col);
        int hInd = calcHorizontalIndicator(grid, row, col);
        if (isPartiallyRestricted(vInd, hInd)) {
            grid[row][col] = flip(vInd);
        } else if (isFullyRestricted(vInd, hInd)) {
            grid[row][col] = vInd;
            grid[row - 1][col] = flip(vInd);
        } else {
            grid[row][col] = Math.abs(vInd) <= 1
                    ? flip(vInd)
                    : Math.abs(hInd) <= 1 ? flip(hInd) : anyBit();
        }
    }

    private static boolean isPartiallyRestricted(int vInd, int hInd) {
        return vInd == hInd;
    }

    private static boolean isFullyRestricted(int vInd, int hInd) {
        return vInd + hInd == 1;
    }

    private static int calcVerticalIndicator(int[][] grid, int row, int col) {
        return calcIndicator(grid, row - 1, col, row - 2, col, 2);
    }

    private static int calcHorizontalIndicator(int[][] grid, int row, int col) {
        return calcIndicator(grid, row, col - 1, row, col - 2, 4);
    }

    private static int calcIndicator(int[][] grid, int row1, int col1, int row2, int col2, int unrestricted) {
        try {
            return grid[row1][col1] * grid[row2][col2] + (grid[row1][col1] - grid[row2][col2]) * unrestricted;
        } catch (IndexOutOfBoundsException e) {
            return unrestricted;
        }
    }

    private static int anyBit() {
        return (int) (Math.random() * 2);
    }

    private static int flip(int bit) {
        return bit == 0 ? 1 : 0;
    }
}