package com.sorald;
import java.util.Scanner;

public class CountNumOccurences {
   public static void main(String[] args){
      Scanner input = new Scanner(System.in);

      int[] frequency = new int[100];


      System.out.println("Enter the first integer: ");
      int number = input.nextInt();

      //Enter up to 100 integers, 0 to terminate
      while (number != 0){
         ++frequency[number];

         //read the next integer
            System.out.print(
                "Enter the next int value (zero to exit): ");
            number = input.nextInt();
      } 
      input.close();

      System.out.println("Value\tFrequency");
      for (int i = 0; i < frequency.length; i++) {
         if (frequency[i] > 0){
            if (frequency[i] > 1)  
               System.out.println(i + " occurs " + frequency[i] + " times");
            else
               System.out.println(i + " occurs " + frequency[i] + " time");
         }
      }
   }
}

