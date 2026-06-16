package com.sorald;
public class C315519{

    private C315519() {
        // Private constructor to make the class inaccessible
    }

    public static boolean allPositive(double[] arr)
    {
        boolean b = true;

        for (int i = 0; i < arr.length; i++)
        {
            if (!(arr[i] > 0))
            {
                b = false;
            }
        }
        return b;
    }
}