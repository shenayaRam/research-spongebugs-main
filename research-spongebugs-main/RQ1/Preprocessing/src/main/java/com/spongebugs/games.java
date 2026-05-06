package com.sorald;
import java.util.Scanner;
public class games {
public static void main(String args[]) {
    Scanner input = new Scanner(System.in);
    System.out.println("How many games have you played? (Limit of 10) : ");
    int gamesplayed = input.nextInt();input.nextLine();
    if ( gamesplayed < 0 || gamesplayed> 10 ) {
         System.out.println("This number is invalid!");
         System.exit(0);
    }
    System.out.println("How many of these games have you finished? (Limit of 10) : ");
    int finishedgames = input.nextInt();input.nextLine();
    if ( finishedgames < 0 || finishedgames > 10 || gamesplayed < finishedgames ) {                
         System.out.println("This number is invalid!");
         System.exit(0);
    }
    int list[]=new int[finishedgames];
    for (int i=0;i<list.length;i++) {
        System.out.println("How many time you took to finish your game " + (i+1) + "?");
        list[i] = input.nextInt();
        input.nextLine();
    }
}
}

