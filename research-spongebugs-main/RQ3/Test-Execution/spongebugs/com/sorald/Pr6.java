package com.sorald;
import java.util.*;
public class Pr6{

    private static final String PLEASE_WRITE_AN_INTEGER = "Please write an integer: ";

  public static void main(String[] args){
    Scanner scan = new Scanner (System.in);
    int num1;
    int num2;
    int num3;
    int sumSecToLast;
    
    System.out.print(PLEASE_WRITE_AN_INTEGER);
    num1 = scan.nextInt();
    System.out.print(PLEASE_WRITE_AN_INTEGER);
    num2 = scan.nextInt();
    System.out.print(PLEASE_WRITE_AN_INTEGER);
    num3 = scan.nextInt();
    
    sumSecToLast = ((num1/10) % 10) + ((num2/10) % 10) + ((num3/10) % 10);
    System.out.println("The subtotal of the 2nd to the last digit = " + sumSecToLast);
    System.out.println();
    
  }//main
}//Pr6
