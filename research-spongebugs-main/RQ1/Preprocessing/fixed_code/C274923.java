package com.sorald;

// Import necessary packages
import java.util.Scanner;

public class C274923 {

    private C274923() {
        System.out.println("Private constructor is not allowed.");
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int z = scanner.nextInt();
        scanner.close();

        printFactors(z);
    }
}