package com.sorald;
import java.util.Scanner;
public class Help
{
   public static void main(String[] args)
   {
      Scanner kb = new Scanner(System.in);
      System.out.println("Enter the letter B: ");
      while(true)
      { 
        char input = kb.nextLine().charAt(0);
        switch(input)
        {
         case 'B':
            System.out.println("Nice Work!");
            break;
         default:
            System.out.println("Try again: ");
        }
      }

   }
}

