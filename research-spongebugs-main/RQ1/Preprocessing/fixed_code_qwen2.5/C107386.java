package com.sorald;
public class C107386{
// <end issue>
static public int fightMath(int one, int two)
{
    if (one < 2 && two < 2) return 0;
    if (one > 1 && two > 1) return 3;
    int n = (one + two) % 2;
    // The line below is commented out, which should not affect the behavior of fightMath
    // return one < two ? 1 + n : 2 - n; // Uncomment this line to test with negative numbers or large values
}