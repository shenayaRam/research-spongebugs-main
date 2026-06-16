package com.sorald;
import java.util.Scanner;

class Ideone
{
    public static void main (String[] args) throws java.lang.Exception
    {
        System.out.println("setcaculatorinput");
        Scanner sc = new Scanner(System.in);
        String z = sc.next();
        System.out.println("setvalueA");
        int a = sc.nextInt();
        System.out.println("setvalueB");
        int b = sc.nextInt();
        int c;
        int d;
        int e;
        int f;
        c = ( a + b );
        d = ( a - b );
        e = ( a * b );
        f = ( a / b );
        if("+".equals(z))
        {
        System.out.println(c);
        }
        if("-".equals(z))
        {
        System.out.println(d);
        }
        if("*".equals(z))
        {
        System.out.println(e);
        }
        if("/".equals(z))
        {
        System.out.println(f);
        }
        System.exit(0);
    }
}

