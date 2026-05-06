package com.sorald;
public class Hourglass {

    public static void printRow(int nStars, int padding) {
        if (nStars == 0)
            return;

        if (padding > 0) {
            System.out.print(" ");
            printRow(nStars, padding - 1);
            System.out.print(" ");
            return;
        } 

        if (nStars <= 0) 
            return;

        System.out.print("*");
        if (nStars > 1) {
            System.out.print(" ");
            printRow(nStars - 1, padding);
        }
    }

    public static void printTop (int height, int padding) {
        if (height == 0)
            return;

        printRow(height,padding);
        System.out.print("\n");
        printTop(height - 1, padding + 1);
    }

    public static void printBottom(int currentHeight, int height, int padding) {
        printRow(currentHeight, padding);
        System.out.print("\n");
        if (currentHeight < height)
            printBottom(currentHeight + 1, height, padding - 1);
    }

    public static void printHourglass(int height) {
        if (height <= 0)
            throw new IllegalArgumentException();

        printTop(height, 0);
        printBottom(1, height, height - 1);
    }

    public static void main(String[] args) {
        printHourglass(5);
    }
}

