package com.sorald;
public class C115857{
public double foo(Double a, Double b) 
{
    if (a == null)
    {
        if (b == null)
        {
            return 0;
        }
        return 999999;
    }
    if (b == null)
    {
        return 999999;
    }
    return b - a;
}

}
