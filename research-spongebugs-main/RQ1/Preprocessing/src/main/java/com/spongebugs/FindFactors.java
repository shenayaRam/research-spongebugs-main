package com.sorald;
import java.util.Arrays;

public class FindFactors
{
    public static void main(String[] args)
    {
        for (int n=0; n<100; n++)
        {
            System.out.println("For "+n+" : "+Arrays.toString(findFactors(n)));
        }
    }

    private static int[] findFactors(int n)
    {
        int p = highestBit(n);
        while (p >= 0)
        {
            int twoPowP = (1 << p);
            int c = n / twoPowP;
            if (c * twoPowP == n)
            {
                return new int[]{c,p};
            }
            p--;
        }
        return null;
    }

    private static int highestBit(int n)
    {
        int b = 0;
        while (n > 1)
        {
            n >>= 1;
            b++;
        }
        return b;
    }
}

