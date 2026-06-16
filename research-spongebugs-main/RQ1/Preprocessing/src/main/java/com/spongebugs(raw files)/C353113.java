package com.sorald;
public class C353113{
public static void main(String args[])
    {
        for (int i = 10; i >= 5; i--)
        {
            printStars(i);
        }

    }

    private static void printStars(int i)
    {
        for (int j = 1; j <= i; j++)
        {
            System.out.print("*");
        }
        System.out.println();
    }

}
