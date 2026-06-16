package com.sorald;
public class C358724{
public static int[] getAllEvens(int[] array)
{
    int numberEvens = 0;
    for (int i = 0; i < array.length; i++)
    {
        if (array[i] % 2 == 0)
        {
            numberEvens++;
        }

    }

    int[] evens = new int[numberEvens]; // This has changed
    int count = 0;
    for (int i = 0; i < array.length; i++)
    {
        if (array[i] % 2 == 0)
        {
            evens[count] = array[i];
            count++;
        }
    }
    return evens;
}

}
