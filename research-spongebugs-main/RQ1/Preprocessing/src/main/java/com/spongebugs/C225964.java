package com.sorald;
public class C225964{
public long trailingZerosInFactorial(long n) {
    int zeros = 0;
    for (long t = 5; t < n; t *= 5) {
        zeros += n / t;
    }
    return zeros;
}

}
