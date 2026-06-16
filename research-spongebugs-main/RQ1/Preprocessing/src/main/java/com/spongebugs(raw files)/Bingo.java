package com.sorald;
import java.util.Scanner;

public class Bingo {

    public static void main(String[] args){
        boolean isInt = false;
        int temp;
        System.out.print("enter a number ");
        do{
             Scanner scan = new Scanner(System.in);

             try
             {
                 temp = scan.nextInt();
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

