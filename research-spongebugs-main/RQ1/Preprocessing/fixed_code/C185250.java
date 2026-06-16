package com.sorald;

import java.util.Scanner;

public class C185250 {
    private C185250() {
        // Default constructor
    }

    public static int recFact(int n) {
        if (n == 0) {
            return 1;
        }
        return n * recFact(n - 1);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = scanner.nextInt();
        System.out.println("Factorial of " + number + " is: " + C185250.recFact(number));
    }
}