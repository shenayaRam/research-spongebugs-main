package com.sorald;
import java.util.Scanner;
class stack2
{
  public static void main (String[] args) 
  {
  int q1=0 , q2 , q3, q4, q5, q6 , q7 ,q8 ,q9 ,q10 , a ;
  boolean correct = false;
  char yn1='Y';
  String s="";
System.out.println(s);
        Scanner input1 = new Scanner( System.in );

        int count = 0 ;
       while (correct == false) 
                { 
        System.out.println("What is the capital city of Canada?");
        System.out.println("Choices:  Toronto, Montreal, Vancouver, Ottawa (capitals count)");
        s  = input1.nextLine();
        System.out.println(s);  
                System.out.println("Are You Sure? (Y/N)");
                char c = input1.next().charAt(0);              // Changed LINE

        if (c=='y')                                    // Changed LINE
                {
        System.out.println("Exiting the program");
               correct = true; //It should now stop the loop and carry on 
                     break;                        
                } 
          if (s.equals("Ottawa"))  //q1 was stated during loop
                    System.out.println("You were correct, The capital is Ottawa");

                else

                    System.out.println("You were wrong");

                }




              //Soon will add int score and add 1 each time its correct
              // will be using 9 more loops the exact same way



    }
 }

