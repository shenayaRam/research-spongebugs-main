package com.sorald;



import java.util.Scanner;

public class MultipleLooping
{
   public static void main(String[] args)
   {
      Scanner keyboard = new Scanner(System.in);

//just stuff to base my code off of

      int integer;
      int firstEntered;
      int numberMultiples;

      System.out.println("Enter an integer: ");

      integer = keyboard.nextInt();
      firstEntered = integer;
      System.out.println("How many multiples of " + integer + " would you like to know?");
         numberMultiples = keyboard.nextInt();

      System.out.println("Listing the first " + numberMultiples + " multiples of " + integer + ": ");

//pretty much everything from here on out.. I'm not sure what to really do.

     for (int i=0;i<numberMultiples;i++){
         integer=integer*firstEntered;
         System.out.println(integer);
     }
   }
}

