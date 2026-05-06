package com.sorald;
public class C229310{
public static int power(int base, int exponent) {
    if(exponent == 0)
        return 1;
    else
        return base * power(base, exponent-1);
}

}
