package com.sorald;
public class C169208{
public static void main(String[] a)
{
    int[] num1= new int[] {5,6,2,8};
    int[] num2= new int[]  {1,4,10,7};

    System.out.println(getMax(num1, num2));
}

private static int getMax(int[] a, int[] b)
{
    int max = Integer.MIN_VALUE;

    for (int val : a)
    {
        if (val > max)
            max = val;
    }

    for (int val : b)
    {
        if (val > max)
            max = val;
    }

    return max;
}

}
