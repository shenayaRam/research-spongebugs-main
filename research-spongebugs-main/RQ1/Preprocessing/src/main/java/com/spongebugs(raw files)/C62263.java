package com.sorald;
public class C62263{
public int calculateSum (int n) {
    int sum = 0;
    while (n > 0) {
        sum += n % 10;
        n /= 10;
    }
    return sum;
}

public int calculateRealSum (int n) {
    while(n > 9) {
        n = calculateSum(n);
    }
    return n;
}

}
