package com.sorald;

public class C162710 {
    // <end issue>

    private C162710() {
        // Constructor implementation
    }

    public static void printPyramid(int number) {
        int size = 5;
        for (int k = 1; k <= size; k++) {
            for (int i = (size+2); i > k; i--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= k; j++) {
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}