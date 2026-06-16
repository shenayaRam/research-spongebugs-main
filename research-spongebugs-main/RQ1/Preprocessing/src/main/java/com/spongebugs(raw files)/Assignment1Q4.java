package com.sorald;


import java.util.Scanner ;

public class Assignment1Q4 {
  public static void main (String [] args) {
    int n, counter1=1, counter2=1 ;
    Scanner kbd = new Scanner(System.in) ;
    System.out.print("Please enter a number between 1 and 9: ") ;
    n = kbd.nextInt() ;

    if(n<=9) {
        while(counter1<=n) { //counter1 keeps track of what line it's on

            if(counter1==1 || counter1==n) { //determines if last line
                counter2=1 ;
                while(counter2<=n) { //does the same as the while for the first line
                    System.out.print(n);
                    counter2=counter2+1 ;
                }
            }
            else { //is it the lines in between
                counter2=1 ;
                while(counter2<=n) {
                    if(counter2==1 || counter2==n) { //is it first or last char
                        System.out.print(n) ;
                    }
                    else {
                        System.out.print(" ") ;
                    }
                    counter2=counter2+1 ;
                }
            }

            System.out.println() ; //makes sure each new line does print on a new line
            counter1=counter1+1 ;
        }
    }
    else {
        System.out.print("Error: The number you have entered is not between 1 and 9") ;
    }
}
}

