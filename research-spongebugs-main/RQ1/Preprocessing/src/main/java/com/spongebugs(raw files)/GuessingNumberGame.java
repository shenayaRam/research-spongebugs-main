package com.sorald;
import java.util.Random;
import java.util.Scanner;

public class GuessingNumberGame {


     static int numberDrawn=0;
    private static int drawNumber() {
        return new Random().nextInt(101);
    }


    public static void main(String[] args) {

        Scanner reader = new Scanner(System. in );

        System.out.println("Guess a number: ");
        int num = Integer.parseInt(reader.nextLine());
        numberDrawn= drawNumber();

        if (numberDrawn > num) {
            System.out.println("The number is greater");
            loop();
        } else if (numberDrawn < num) {
            System.out.println("The number is lesser");
            loop();
        } else {
            System.out.println("Congratulations, your guess is correct!");
        }
    }

    public static void loop() {

        Scanner reader = new Scanner(System. in );
        System.out.println("Guess a number: ");
        int num = Integer.parseInt(reader.nextLine());

        if (numberDrawn > num) {
            System.out.println("The number is greater");
            loop();
        } else if (numberDrawn < num) {
            System.out.println("The number is lesser");
            loop();
        } else {
            System.out.println("Congratulations, your guess is correct!");
        }
    }
}

