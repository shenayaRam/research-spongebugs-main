package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C339441() {
}

public class C339441 {
    static int[][] cols = {
        {1, 2, 3, 4},
        {1, 2, 3, 4},
        {1, 2, 3, 4}
    };

    public static void run(int columnNumber) {
        cols[columnNumber - 1][0] = 500;
    }
}