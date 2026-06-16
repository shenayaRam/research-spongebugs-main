package com.sorald;
public class C391767 {

private C391767() {
    // This is a private constructor to prevent instantiation of the object
}

static int gcd(int a, int b) {
    while (b != 0) {
        int t = a;
        a = b;
        b = t % b;
    }
    return a;
}

}