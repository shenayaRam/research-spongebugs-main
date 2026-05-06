package com.sorald;
public class C341811{
 static int sumOfDigits(int a){
    int m = a; int sum = 0;
    while (m>0){
        sum = sum + (m%10);
        m /= 10;
    }
    return sum;
 }

}
