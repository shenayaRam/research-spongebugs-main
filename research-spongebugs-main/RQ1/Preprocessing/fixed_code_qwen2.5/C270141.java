package com.sorald;

public class C270141 {
    // <end issue>

    private int sPrimeBackup = 0;
    private int reverse = 0;

    public static boolean IsItPalin(int sPrime) {
        // Remove all import statements and methods from the class.
        // Modify the logic to correctly identify palindromic numbers.
        
        int sPrimeBackup = sPrime;
        int reverse = 0;

        while (sPrime > 0) {
            reverse = reverse * 10 + sPrime % 10;
            sPrime = sPrime / 10;
        }

        return (sPrimeBackup == reverse);
    }
}