package com.sorald;
public class C361752{
private static final int[] array =
{ 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 26, 4, 4, 4, 4,
  4, 4, 4, 4, 4, 4, 4, 26, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 26, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 26, 4, 4, 4, 4, 4,
  4, 4, 4, 4, 4, 4, 26, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 26, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4 };

private static final int height = 12;
private static final int width = 8;

public static void main(String[] args) {
    int[][] result = new int[height][width];
    int index = 0;
    //write on rows first then columns
    for (int row = 0; row < height; row++) {
        for (int col = 0; col < width; col++) {
            result[row][col] = array[index];
            index++;
        }
    }

    //print the matrix
    for (int row = 0; row < height; row++) {
        for (int col = 0; col < width; col++) {
            if (col < 7) {
                System.out.print(result[row][col] + "\t");
            } else {
                System.out.print(result[row][col] + "\n");
            }
        }
    }
}

}
