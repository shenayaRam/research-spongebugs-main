package com.sorald;
public class C286532{
 public static String prime(int x,int temp )
    {
        if(x == 1)
        {
           return "prime";
        }
        if(x != temp)
        {
            if(x%temp == 0)
            {
                return("not a prime");
            }
            else
            {
                return prime(x,temp+1);
            }
        }
        else
                return("prime");
    }

}
