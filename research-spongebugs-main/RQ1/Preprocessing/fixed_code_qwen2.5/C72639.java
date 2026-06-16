package com.sorald;
public class C72639 {
    // Private constructor to ensure no instances of this class are created outside its own package.
    private C72639() {}

    // Method to print a pyramid with numbers from 1 to the given number
    public static void NumPyramid(int number) {
        for (int i = 1; i <= number; ++i) {
            for (int x = 1; x <= i; ++x) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }

}