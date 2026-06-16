package com.sorald;
import java.io.*;
import java.util.*;

public class Records {

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("1.Add \n 2.Delete \n 3.Update \n 4.Show \n 5.Exit");
            System.out.println("Enter your Choice : ");
            choice = -1;
            Scanner sc = new Scanner(System.in);

            // validate the next thing in your scanner is an int
            // otherwise, sc.nextInt() might cause an exception
            if (sc.hasNextInt()){
                choice = sc.nextInt();
                switch (choice) {
                    case 1: System.out.println("Getting ready to Add a Record ");
                    // ...
                    break;

                    case 2: System.out.println("Getting ready to Delete a Record ");
                    // ...
                    break;

                    case 3: System.out.println("Getting ready to Update a Record ");
                    // ...
                    break;

                    case 4: System.out.println("Here is your record ");
                    // ...
                    break;

                    case 5: System.out.println("Out we go.");
                    // skip System.exit(0), your main method ends 
                    // automatically when you leave your do/while loop
                    break;

                    default: System.out.println("Try again");
                    break;
                } 
            }
        // if choice == 5 it ends, otherwise, starts over...
        } while ( choice != 5 );
    }

}

