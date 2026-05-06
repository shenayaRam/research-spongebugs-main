package com.sorald;
public class FourConsecutiveOnes {

    public static boolean fourOnes(final int[][] input, int x, int y, int remaining) {
        if (remaining == 0) {
            return true;
        }
        if (y == input[0].length) {
            remaining = 4;
            y = 0;
            x = x + 1;
        }
        if (x == input.length) {
            return false;
        }
        if (input[x][y] == 1) {
            return fourOnes(input, x, y + 1, remaining - 1);
        } else {
            return fourOnes(input, x, y + 1, 4);
        }
    }

    public static int[][] transpose(final int[][] input) {
        int[][] result = new int[input[0].length][input.length];
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[0].length; j++) {
                result[j][i] = input[i][j];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        final int[][] input = new int[][]{
                new int[] {1, 1, 0, 0},
                new int[] {1, 1, 1, 0},
                new int[] {0, 0, 0, 0},
                new int[] {1, 0, 0, 0},
        };

        System.out.println(fourOnes(input, 0, 0, 4) || fourOnes(transpose(input), 0, 0, 4));
    }
}

