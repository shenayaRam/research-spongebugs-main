package com.sorald;
import java.util.Scanner;

public class AnyClass{
    static Scanner scan = new Scanner(System.in);
    public static void main(String[] a){
        System.out.println("How many numbers you want to enter: "); 
        int n = scan.nextInt();
        int[] array = new int[n];
        System.out.println("Now enter "+n+" numbers: ");
        for(int i=0 ; i<n ; i++)
            array[i] = scan.nextInt();              
    }
  }

