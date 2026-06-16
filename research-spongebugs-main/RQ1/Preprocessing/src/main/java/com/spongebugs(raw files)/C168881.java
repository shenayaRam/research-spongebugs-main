package com.sorald;
public class C168881{
public static void main(String[] args){
     double d = 0.000000000000120006130031;

     System.out.println(round(d, 5));
 }

 private static double round(double d, int precision) {
    double factor = Math.pow(10D, precision);
    int value = (int)d;
    double re = d-value;


    if (re * factor <= 0.1 && d != 0) {
        while (re * factor <= 0.1) {
            factor *= 10;
        }
        factor *= Math.pow(10D, precision);
    }
    re = ((int)(re*factor))/factor+value;

    return re;
}

}
