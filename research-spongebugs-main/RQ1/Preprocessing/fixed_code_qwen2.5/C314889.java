package com.sorald;
public class C314889 {
    private final int numberPerLine; // Initialize with 10 as the maximum allowed line length

    public C314889(int numberOfLines) {
        this.numberPerLine = numberOfLines;
    }

    public static void printChars(char ch1, char ch2, int numberOfLines) {

        for (char i = ch1; i <= ch2/* - (int) ch1*/; i++) { //starting at ch1, loops until ch2

            if (i % numberPerLine == 0) {      //max 10 characters per line
                System.out.println(i);
            }
            else {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        C314889 printer = new C314889(5); // Example usage: print numbers from 1 to 10 with a maximum line length of 5
    }
}