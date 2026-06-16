package com.sorald;
class reciprocal
{
    public static void main ( int n)
    {
        float i,a,s=0;
        for(i=1;i<=n;i++)
        {
            a= 1/i;
            s+=a;
        }
        System.out.print( "sum is "+s);
    }
}

