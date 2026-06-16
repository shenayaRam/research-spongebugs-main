package com.sorald;
public class C152559{
// <end issue>

/**
 * Draws numbers in a 10x10 grid starting from 1.
 */
public static void drawNumbers() {
    for (int line = 1; line <= 10; line++) {
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 2; j++) {
                if(i==10) {
                    System.out.print(0);        
                } else {
                    System.out.print(i);
                }
            }
        }
    }
}


**Explanation**: This code defines a class `C152559` with a method `drawNumbers` that draws numbers in a 10x10 grid starting from 1. The method iterates through each cell of the grid, prints the number and checks if it's at the end of the line (which is determined by the value of `j`).