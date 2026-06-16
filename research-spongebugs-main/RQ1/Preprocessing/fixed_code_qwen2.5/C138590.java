package com.sorald;

public class C138590 {
    // <end issue>

    private C138590() { } // Hide the implicit public one

    public static void printTicket(int[] array) {
        int i;
        for (i = 0; i < array.length; i++) {
            if (i == array.length - 1) {
                System.out.print("MEGA:"); // Adds word MEGA before last element
            }
            System.out.print(array[i] + " "); // Prints all elements, last one after MEGA word
        }
    }
}