package com.sorald;
public class C270126{
public static boolean IsItPalin(int sPrime) {
    int copy = sPrime;
    int reverse = 0;

    while (sPrime > 0) {
        int p = sPrime % 10;
        reverse = reverse * 10 + p;
        sPrime = sPrime / 10;
    }

    return copy == reverse;
}      

}
