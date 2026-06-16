package com.sorald;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Assignment3 {
    public static void main(String[] args) {
        Scanner dylan = new Scanner(System.in);

        double homework;
// <end issue>

        double quiz;
// <end issue>

        double test;
// <end issue>

        int choice;
        String name;
        // Note the changes
        List<String> names = new ArrayList<>();

        System.out.println("Enter 1 or 2: \n 1 - Average grades \n 2 - Quit");
        choice = dylan.nextInt();

        if (choice == 1) {

            System.out.println("What is your name?");
            name = dylan.next();
            //This list will have the name of the user. 
            names.add(name);
            System.out.println("Your Name--"+name);
            System.out.println("Stored List--"+names);
        }

        else if (choice == 2) {

            System.out.println("Exiting program.");
        }

        else {
            System.out.println("Invalid response, exiting program.");
        }

        // close the Scanner object
        dylan.close();
    }
}