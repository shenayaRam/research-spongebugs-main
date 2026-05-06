package com.sorald;
import java.util.*;
import java.io.*;

public class ChargeAccountModi {

    public boolean sequentialSearch(double chargeNumber) throws IOException {
        Scanner keyboard= new Scanner(System.in);
        int index = 0;
        boolean found = false;
        System.out.print("Enter the Charge Account Number: " );
        chargeNumber = keyboard.nextInt();
        int[] tests = new int[18];
        int i = 0;
        File file = new File ("Names.txt");
        Scanner inputFile = new Scanner(file);

        while(inputFile.hasNext() && i < tests.length ) {
            tests [i] = inputFile.nextInt();
            i++;
        }
        inputFile.close();

        for (index = 0 ; index < tests.length ; index ++ ) {
            if (tests[index] == chargeNumber) {
                found = true;
            }
        }
        keyboard.close();
        return found;
    }

    public boolean sequentialSearchAlternative(double chargeNumber) throws IOException {
        Scanner keyboard= new Scanner(System.in);
        boolean found = false;
        System.out.print("Enter the Charge Account Number: " );
        chargeNumber = keyboard.nextInt();
        int tests = 18;
        int i = 0;
        File file = new File ("Names.txt");
        Scanner inputFile = new Scanner(file);
        while(inputFile.hasNext() && i<tests) {
            if (inputFile.nextInt() == chargeNumber) {
                found = true;
                break;
            }
            i++;
        }
        inputFile.close();
        keyboard.close();
        return found;
    } 

    public static void main(String[] args) {
        double chargeNumber = 0;
        ChargeAccountModi object1 = new ChargeAccountModi();
        try {
            System.out.println("The search result is : " + object1.sequentialSearch(chargeNumber));
        } catch (Exception e) {
            //Handle the exceptions here
            //The most likely exceptions are:
            //java.io.FileNotFoundException: Names.txt - Cannot find the file
            //java.util.InputMismatchException - If you type something other than a number
            e.printStackTrace();
        }
    }
}

