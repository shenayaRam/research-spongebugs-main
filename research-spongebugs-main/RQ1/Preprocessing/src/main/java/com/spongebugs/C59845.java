package com.sorald;
public class C59845{
public static int[][] fliprows(int array[][]) {

    int temp[][] = new int[array.length][array[0].length];
    int j;
    for (int i = 0; i < array.length; ++i) {
        j = array.length - 1 - i;       
        temp[i] = array[j];
    }
    return temp;
}

public static int[][] flipcolumns(int array[][]) {
    int temp[][] = new int[array.length][array[0].length];

    for (int i = 0; i < array.length; ++i) {
        for (int j = 0; j < array[i].length; ++j) {
            temp[i][j] = array[i][array[i].length - j - 1];
        }
    }
    return temp;
}

public static void main(String[] args) {
    int array[][] = {{1, 2, 3}, {3, 2, 1}, {2, 1, 3}};
    array = fliprows(array);

    for (int i = 0; i < array.length; ++i) {
        for (int j = 0; j < array[i].length; ++j)
            System.out.print(array[i][j]);

        System.out.println();
    }
}

}
