package com.sorald;
   import  java.util.Scanner;
/**
   <P>{@code java TenIntsOrNeg1}</P>
 **/
public class TenIntsOrNeg1  {
   public static final void main(String[] ignored)  {
     int maxInts = 10;
     int[] ints = new int[maxInts];

     Scanner scan = new Scanner(System.in);

     System.out.println("Please enter 10 integers, or -1 to quit.");

     int idx = 0;

     //Keep going for all ten elements...
     while(idx < 10)  {
        System.out.print((idx + 1) + ": ");

        int inputNum = scan.nextInt();   //Assumes it *IS* an int

        //...unless they enter -1 to terminate.
        if(inputNum == -1)  {  
           //End-condition. Number is not stored
           break;
        }

        //Not -1. Store it.
        ints[idx++] = inputNum;
     }

     System.out.println("DONE. Printing:");

     for(int i = 0; i < ints.length; i++)  {
        System.out.println(i + ": " + ints[i]);
     }
   }
}

