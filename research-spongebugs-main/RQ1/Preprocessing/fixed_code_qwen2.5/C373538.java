package com.sorald;
public class C373538{
private final int zahl;

public C373538(int zahl)
{
    this.zahl = zahl;
}

public static boolean istQuadratzahl(int zahl)
{
    int n = (int) Math.sqrt(zahl);

    if (n*n == zahl)
        return true;    
    else 
        return  false;
}
}