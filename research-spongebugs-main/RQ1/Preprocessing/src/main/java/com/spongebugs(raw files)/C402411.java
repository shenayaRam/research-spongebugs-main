package com.sorald;
public class C402411{
static int solution(int X, int Y, int D){

    double count=((double)Y-(double)X)/(double) D;

    return (int)Math.ceil(count);
 }

}
