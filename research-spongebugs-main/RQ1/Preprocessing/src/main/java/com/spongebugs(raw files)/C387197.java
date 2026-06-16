package com.sorald;
public class C387197{
public static double Rnd(double d)
{
    d *= 100;
    d += .5;
    d = (int)d;
    d /= 100;
    return d;
}

}
