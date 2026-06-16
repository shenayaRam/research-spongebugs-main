package com.sorald;
public class C72639{
public static void NumPyramid(int number)
{
    for (int i = 1; i <= number; ++i)
    {
        for (int x = 1; x <= i; ++x)
        {
            System.out.print(x + " ");
        }

        System.out.println();
    }
}

}
