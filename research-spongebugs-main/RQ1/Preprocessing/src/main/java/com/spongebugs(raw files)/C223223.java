package com.sorald;
public class C223223{
public static void fill(String[][] grid) {
    for (int y = 0; y < 8; y++) {
        for (int x = 0; x < 8; x++) {
            grid[y][x] = (char) (65 + y) + "" + (x + 1);
        }
    }
}

}
