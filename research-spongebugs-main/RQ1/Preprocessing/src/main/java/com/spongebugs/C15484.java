package com.sorald;
public class C15484{
public int additionCalc() { // not void anymore - it returns an int
    int Min = 1;
    int Max = 99;
    int a = Min + (int)Math.random()*(Max-Min);
    int b = Min + (int)Math.random()*(Max-Min);
    int c = (int) a + b;
    return c; // return the sum
}

}
