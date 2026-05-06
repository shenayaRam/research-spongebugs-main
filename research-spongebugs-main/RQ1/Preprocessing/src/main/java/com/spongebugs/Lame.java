package com.sorald;
import java.util.Scanner;

public class Lame
{
  public static void main(String[] args)
  {
    Scanner input = new Scanner(System.in);
    int answer;

    System.out.println("Welcome to Rod's java game");
    System.out.println("Have fun!");
    System.out.println("*****RULES AND TIPS ARE IN THE FIRST AND ONLY COMMENT*****");
    System.out.println("You come to a fork in the road. Which way do you go?");
    System.out.println("Enter 1 for left or 2 for right");
    answer = input.nextInt();

    if (answer == 1)
    {
      Dead();
    }
    if (answer == 2)
    {
      Right();
    }
  }
  public static void Dead()
  {
    Scanner input = new Scanner(System.in);
    System.out.println("Wrong decision, you died. Recompile and try a different path!");
  }
  public static void Right()
  {
    int answer1;

    Scanner input = new Scanner(System.in);
    System.out.println("");
    System.out.println("You walk down the right path and come to a peculiar house.");
    System.out.println("It's getting dark outside and the sign says beware of wolves.");
    System.out.println("Do you stay in the house for the night or sleep under a tree?");
    System.out.println("Enter 1 for the house or 2 for the tree");
    answer1 = input.nextInt();

    if (answer1 == 1)
    {
      House();
    }
    if (answer1 == 2)
    {
      Tree();
    }
  }
  public static void House()
  {
    int answer2;

    Scanner input = new Scanner(System.in);
    System.out.println("");
    System.out.println("You survived the night and continue your adventure!");
    System.out.println("");
    System.out.println("Beyond the house there is a man being robbed by a thug");
    System.out.println("What do you do?");
    System.out.println("Enter 1 to continue walking or 2 to help him");
    answer2 = input.nextInt();

    if (answer2 == 1)
    {
      Dead1();
    }
    if (answer2 == 2)
    {
      Help();
    }
  }
  public static void Tree()
  {
    int answer4;

    Scanner input = new Scanner(System.in);
    System.out.println("");
    System.out.println("You survived the night and continue your adventure!");
    System.out.println("");
    System.out.println("Beyond the house there is a man being robbed by a thug");
    System.out.println("What do you do?");
    System.out.println("Enter 1 to continue walking or 2 to help him");
    answer4 = input.nextInt(); // <----- CHANGE answer2 to 4

    if (answer4 == 1)
    {
      Dead1();
    }
    if (answer4 == 2)
    {
      Help();
    }
  } // <---- ADD PARENTHESIS HERE
    public static void Dead1()
    {
      Scanner input = new Scanner(System.in);
      System.out.println("As you attempt to continue walking, the thug stops you");
      System.out.println("Before you can say anything, he unsheaths his sword and kills               you!");
      System.out.println("Wrong decision, you died. Recompile and try a different path!");
    }
    public static void Help()
    {
      int answer3;

      Scanner input = new Scanner(System.in);
      System.out.println("");
      System.out.println("As you run over to help the man, the thug attacks you!");
      System.out.println("You defeat the thug easily, and he drops his Iron Sword!");
      System.out.println("****IRON SWORD OBTAINED****");
      System.out.println("");
      System.out.println("");
      System.out.println("You continue your journey.");
      System.out.println("After a few hours of walking, you get to a dark castle.");
      System.out.println("Your sense of adventure draws you towards the castle");
      System.out.println("You enter, and are immediately greeted by a spiral staircase.");
      System.out.println("Enter 1 to go up the staircase or 2 to continue walking");
      answer3 = input.nextInt();

      if (answer3 == 1)
      {
        Staircase();
      }
      if (answer3 == 2)
      {
        Continuewalking();
      }
     } // <---- ADD PARENTHESIS HERE
     public static void Staircase()
     {
       Scanner input = new Scanner(System.in);
       System.out.println("You die. The end.");
     }
     public static void Continuewalking()
     {
       Scanner input = new Scanner(System.in);
       System.out.println("You die. The end.");
     }
    //} <- REMOVE THEM
  //} <- REMOVE THEM
}

