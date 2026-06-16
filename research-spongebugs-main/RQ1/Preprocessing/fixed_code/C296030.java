package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C296030 {
    private static final String[][] EMPTY_MATRIX = new int[0][0];

    public static String matrixToString(int[][] a) {
        // Add a private constructor to hide the implicit public one.
        if (a == null || a.length == 0) {
            return "[]";
        }

        List<Integer> rowNumbers = new ArrayList<>();
        for (int[] row : a) {
            rowNumbers.add(row.length);
        }
        int minRowNumber = Math.min(1, Math.max(0, rowNumbers.size()));
        int maxRowNumber = Math.min(a.length, Math.max(0, rowNumbers.size()));

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < minRowNumber; i++) {
            for (int j = 0; j < rowNumbers.get(i); j++) {
                result.append(a[i][j] + " ");
            }
            if (i != maxRowNumber - 1) {
                result.append("\n");
            }
        }

        return result.toString();
    }
}