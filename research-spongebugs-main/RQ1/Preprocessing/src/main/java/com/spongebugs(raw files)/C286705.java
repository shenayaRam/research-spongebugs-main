package com.sorald;
public class C286705{
public static void printGrid(int rows, int cols) {
    for (int i = 1; i <= rows; i++) {
        System.out.print(i); // initial operation
        for (int j = i + rows; j <= cols * rows; j = j + rows) {
            System.out.print(", " + j);
        } // iterative operation
        System.out.println(); // final operation
    }
}

}
