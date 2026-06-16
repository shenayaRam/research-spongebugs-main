package com.sorald;
public class C352830 {
    public static void main(String[] args) {
        //define size of matrix
        int n = 2;
        int m = 2;

        String input = "3";

        //if size of string is less than matrix size we append 0 to it
        if (input.length() < n * m) {
            int diff = n * m - input.length();

            for (int i = 0; i < diff; i++) {
                input = "0" + input; //pad zeroes to the string
            }
        }

        int board[][] = new int[n][m]; //declare matrix

        //populate matrix
        int stringPosition = 0; //position in the string starting from the left
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                board[i][j] =
                        Character.getNumericValue(input.charAt(stringPosition)); //transfrom char to int, then assign it to matrix
            stringPosition++; //increment position
        }

        //display matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.println("board[" + i + "][" + j + "] = " + board[i][j]);
            }
        }
    }
}