package com.sorald;

import java.util.Scanner;


public class Pallinnumber
{
    public static void main(String[] args) 
    {

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number");
        int x = s.nextInt();
        int z= reversenum(x);
       System.out.println(z);
       Pallinnum(z);

}

    public static int reversenum(int n)
    {
        int num=0;
        while(n>0)
        {
            num = num*10;
            num=num+n%10;
            n/=10;
        }
    return num;
    }
public static boolean Pallinnum(int n)
{
    if(n==reversenum(n)){
        System.out.println("It is a Pallindrome number");
        return true;
    }
    else 
        {   

            System.out.println("It is not an Pallindrome number");
            return false ;

        }
    }
}

