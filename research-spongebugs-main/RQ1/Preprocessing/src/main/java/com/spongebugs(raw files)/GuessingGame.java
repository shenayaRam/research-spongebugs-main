package com.sorald;


import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {
        //storing the hidden number in a variable
        int hiddenNum = 10;
        //introducing the scanner class (for user input)
        Scanner input = new Scanner(System.in);
        //asking user to enter a random number

        //counter to counter the number of guesses
        int numOfGuesses = 0;
        while (true) {
            System.out.println("Enter a numebr by guessing: ");
            //Storing that into a variable
            int guessedNum = input.nextInt();
            numOfGuesses++; //increment the number of guesses
            //Checking wheather the number is matched
            if (guessedNum == hiddenNum) {
                System.out.println("Congratulation! Your number is matched");
                System.out.println("You have made " + numOfGuesses + " attempts to find the number!");
                //If matched number found, terminate the program
                System.exit(0);
                //checking another condition
            } else if (guessedNum < hiddenNum) {
                System.out.println("Not matched! Try a bigger number");

                //checking another condition
            } else if (guessedNum > hiddenNum) {
                System.out.println("Not matched! Try a smaller number");

            }    
        } 
    }    
}

