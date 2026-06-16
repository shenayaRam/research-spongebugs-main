package com.sorald;

public class C266402 {
    private int[] acceptedInput = new int[]{1, 2, 3, 4};

    public static boolean isValidInput(int input, int[] acceptedInput) { //Iterate through the accepted inputs
        for (int val : acceptedInput) { //Iterate through the accepted inputs
            if (input == val) {
                return true;
            }
        }
        return false;
    }
}