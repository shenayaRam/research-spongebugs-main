package com.sorald;
public class C331252{
public static void printPascalsTriangle(int n)
{
    long number=11l;
    for(int i=0;i<=n;i++)
    {
        System.out.println(new Double(Math.pow(number,i)).longValue());
    }
}

}
