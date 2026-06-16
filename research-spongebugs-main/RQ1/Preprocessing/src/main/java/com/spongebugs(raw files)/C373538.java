package com.sorald;
public class C373538{
public static boolean istQuadratzahl(int zahl)
{
    int n = (int) Math.sqrt(zahl);

    if (n*n == zahl)
        return true;    
    else 
        return  false;
}

}
