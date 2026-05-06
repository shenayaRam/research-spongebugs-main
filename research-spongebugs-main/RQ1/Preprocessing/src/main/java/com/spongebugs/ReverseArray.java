package com.sorald;
import java.util.Scanner;

public class ReverseArray{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Please input the size of array: ");
        int arraySize = sc.nextInt(); //Stores user input
        double[] myArray = new double[arraySize]; //Create array[userInput]

        System.out.print("Please input " + arraySize + " double numbers: ");//Collect user input

        for(int i = 0; i < myArray.length; i++){
            if (sc.hasNextDouble()) {
                myArray[i] = sc.nextDouble(); //Insert user input into array
               }
        }           

        // Reverse myArray
        for(int i = 0, j =  myArray.length-1; i < (myArray.length/2); i++, j--){
            Double temp = myArray[i];
            myArray[i] = myArray[j];
            myArray[j] = temp;          
        }
        //Print the reversed myArray
        System.out.println("After reverse order: ");
        for (int i=0;i<arraySize;i++) 
            System.out.println(myArray[i]);
    }
}

