package com.sorald;

import java.util.Scanner;

public class Bingo {

    public static void main(String[] args) {
        boolean isInt = false;
        System.out.print("enter a number ");
        try (Scanner scan = new Scanner(System.in)) {
            do {
                try {
                    scan.nextInt();
                    isInt = true;
                } catch (Exception e) {
                    System.out.println("Couldn't read number. Reason - " + e.getMessage());
                    System.out.println("Enter a valid number ");
                    scan.nextLine();
                }
            } while (!isInt);
        }
    }
}