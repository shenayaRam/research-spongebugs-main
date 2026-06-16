package com.sorald;
import java.util.Scanner;

public class ConditionCheck {
    public static void main(String[] args) {
       Scanner BIO = new Scanner(System.in);

       System.out.print("#Please enter the student number : ");
       int studentNumber = BIO.nextInt();

       if(studentNumber > 0) {
        System.out.print("#Please enter the coursework mark : ");
        int courseWork = BIO.nextInt();

        System.out.print("#Please enter the exam mark : ");
        int examMark = BIO.nextInt();

        double average = (double)(courseWork + examMark) / 2;
        System.out.printf("sn = " + studentNumber
                + " ex = " + examMark + " cw = " + courseWork 
                + " mark = " + average);
        } else {
            System.out.print("#End of data");
        }
   }

}

