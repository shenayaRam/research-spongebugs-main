package com.sorald;
import java.util.Scanner;

class Tutorial {
    public static void main (String args[]){
         System.out.println("Who goes there?");
         Scanner s = new Scanner(System.in);
         String name = s.next(); // get the token
         if ("me".equals(name) || "Me".equals(name) ){
            System.out.println("Well, good for you smartass.");
         } else System.out.println("Well good meet");
    }
}

