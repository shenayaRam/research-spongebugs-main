package com.sorald;
public class C53690{
static int gcd(int a, int b) {
    if(b == 0) return a;
    else return gcd(b, a%b);
}

}
