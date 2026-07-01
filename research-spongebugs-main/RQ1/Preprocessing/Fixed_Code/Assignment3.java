package com.sorald;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Assignment3 {
    public static void main(String[] args) {
        Scanner dylan = new Scanner(System.in);

        int choice;
        String name;
        List<String> names = new ArrayList<>();

        System.out.println("Enter 1 or 2: \n 1 - Average grades \n 2 - Quit");
        choice = dylan.nextInt();

        if (choice == 1) {
            System.out.println("What is your name?");
            name = dylan.next();
            names.add(name);
            System.out.println("Your Name--" + name);
        } else if (choice == 2) {
            System.out.println("Exiting program.");
        } else {
            System.out.println("Invalid response, exiting program.");
        }

        dylan.close();
    }
}