package com.sorald;
import java.io.*; 
import java.util.Scanner;
public class prime {

    private static final String YOU_HAVE_HAVE_ENTERED = "You have have entered ";
 
  static Scanner sc = new Scanner(System.in);
  public static void main(String args[])  
  { 
    int EnteredNumbers = 0;
    int Positive = 0;
    int Negative = 0;
    int NegativeSum = 0;
    double AveragePositive = 0;
    int num = 0;
    int PosTotal = 0;
    System.out.println("Enter '0' to quit."); 
    System.out.println("Enter Numbers: "); 
    do { 
      try {
      num = sc.nextInt();
      }
      catch(Exception e) {System.out.println("Invalid integer!"); System.exit(0); }
      if(num<0) { Negative++; NegativeSum += num; }
      if(num>0){ Positive++; PosTotal += num; }
      EnteredNumbers++;
    } while(num != 0); 
      AveragePositive = PosTotal / Positive;
      EnteredNumbers -= 1;
      System.out.println(YOU_HAVE_HAVE_ENTERED+EnteredNumbers+ " numbers!");
      System.out.println(YOU_HAVE_HAVE_ENTERED+Positive+ " Positive numbers!");
      System.out.println("The Average of the Positive Numbers is "+AveragePositive+ "!");
      System.out.println(YOU_HAVE_HAVE_ENTERED+Negative+ " Negative numbers!");
      System.out.println("The Sum of the Negative numbers is "+NegativeSum+ "!");
  } 
}

