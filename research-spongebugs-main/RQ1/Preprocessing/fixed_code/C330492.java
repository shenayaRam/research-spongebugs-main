package com.sorald;
public class C330492{

    private static double calcTotal(int pennies, int nickels, int dimes, int quarters)
    {
        return ((pennies * 0.01) + (nickels * 0.05) + (dimes * 0.10) + (quarters * 0.25));
    }
}