package com.sorald;
import java.util.Scanner;

public class StackFlow {




    public static void main(String[] args) {
      Scanner console = new Scanner(System.in);

        final int Username = 3387;
        final int Password = 5183;
        final int AccountNumber = 22334455;

         int EnteredUsername;
         int EnteredPassword;
         int EnteredAccountNumber;
        for(int s=0;s<=3;s++)
        {if (s<3)
        {System.out.println("Enter Username");
        EnteredUsername = console.nextInt();
        System.out.println("Username Entered is " + EnteredUsername);
        System.out.println("Enter Password");
        EnteredPassword = console.nextInt();
        System.out.println("Password Entered is " + EnteredPassword);
        System.out.println("Enter Account Number");
        EnteredAccountNumber = console.nextInt();
        System.out.println("Account Number Entered is " + EnteredAccountNumber);
        if (Username == EnteredUsername && (Password == EnteredPassword)
                && (AccountNumber == EnteredAccountNumber)) {
            System.out.println("Welcome");
            break;
        }
        else {
            System.out.println("Wrong Username, Password or Account Number. Please try again");
        }
        }
            else
        {
            System.out.println("You waste your 3 chances Bye-Bye");
        }
    }

}}

