package com.sorald;

import java.util.Scanner;

public class Bingo {

    public static void main(String[] args){
        boolean isInt = false;
        int temp = 0;
// <end issue>
        System.out.print("enter a number ");
        do{
             Scanner scan = new Scanner(System.in);

             try
             {
                 temp = scan.nextInt();
// <end issue>
                 isInt = true;
             }
             catch(Exception e)
             {
                System.out.println("Couldn't read number. Reason - "+e.getMessage()); 
                System.out.println("Enter a valid number ");
             }

        }while(!isInt);

    }
}