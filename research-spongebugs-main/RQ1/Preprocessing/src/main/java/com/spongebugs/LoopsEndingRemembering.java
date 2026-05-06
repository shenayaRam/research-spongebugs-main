package com.sorald;
import java.util.Scanner;

public class LoopsEndingRemembering {

public static void main(String[] args) {
    // program in this project exercises 36.1-36.5
    // actually this is just one program that is split in many parts

    Scanner reader = new Scanner(System.in);

    int count = 0;
    int sum = 0;
    int endingVariable = -1;
    int input = 0;
    double average;



    while (input >= endingVariable) {


        System.out.println("Type numbers: ");
        input = Integer.parseInt(reader.nextLine());
        sum += input;   // you were doing mistake here.
        average = (double)sum / count;
        count++;

        if (input == endingVariable) {
            System.out.println("Thank you and see you later!");
            System.out.println("The sum is " + sum);
            System.out.println("How many numbers: " + count);
            System.out.println("Average: " + average);
            break;

        } 

    }

}
}

