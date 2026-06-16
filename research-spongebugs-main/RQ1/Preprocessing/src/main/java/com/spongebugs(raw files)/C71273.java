package com.sorald;
public class C71273{
public static double myPow(double a, double b){
    double res =1;
    for (int i = 0; i < b; i++) {
        res *= a;
    }
    return res;
}

}
