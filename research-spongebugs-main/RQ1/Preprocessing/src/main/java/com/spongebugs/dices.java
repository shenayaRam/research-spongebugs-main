package com.sorald;
import java.util.Random;
import java.util.Scanner;

   public class dices {

    public static void main(String[] args) {

        System.out.println("Enter Desired dice sum(2 to 12 inclusive): ");
        Scanner console = new Scanner(System.in);
        int number = console.nextInt();
        if (number >= 2 && number <= 12) //if a valid number was entered
            System.out.println("number " + number + " took " + number(number) + " tries");
            //call method from main and display the number of tries
        else
            System.out.println("Invalid input");
    }

    public static int number(int number) {
        Random rand = new Random();
        int sum = 0;
        int tries = 0;

        do {                               //You want the loop to execute at least
                                           //once before checking the condition
                                           //So use a do...while loop
            int roll1 = rand.nextInt(6) + 1;
            int roll2 = rand.nextInt(6) + 1;
            sum = roll1 + roll2;
            tries++;

        } while (sum != number); //exits when sum is equal to number
        return tries;            //return tries to the caller
    }
}

