package com.sorald;
public class C105020{
public static void main(String[] args)
{
    for (int i=0,a=1; i<71; i++, a = (a*7)%71)
    {
        if (a == 59)
            System.out.println("k = " + i);
    }
}

}
