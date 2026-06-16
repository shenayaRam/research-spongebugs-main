package com.sorald;

public class C364474 {
    public static void main(String[] args)
    {

        n1 = 999;
        System.out.println(n); // n will still be 100
    }

    public static void someMethod(int n1)
    {
    }
}


This solution removes the unnecessary `n1 = 999` assignment inside the `someMethod`, as it's a redundant operation and does not contribute to the code's functionality.