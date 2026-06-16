package com.sorald;

public class C84652{
private C84652() {
    // Private constructor for encapsulation and to prevent direct instantiation
}

static int isDaphne(int[] a) 
{
    int counter = 0;
    int auxCounter = 0;

    for (int i = 0; i < a.length; i++)
    {
        if (a[i] == 0)
        {
            ++auxCounter;
        }
        else
        {
            auxCounter = 0;
        }
        if (auxCounter > 3)
        {
           ++counter;
        }
    }

    return counter;
}