package com.sorald;

public class C395565 {
    private int primeNumber(int n) {
        int i = 1, factor = 0;
        while (i <= n) {
            if (n % i == 0) {
                factor++;
            }
            i++;
        }
        return (factor == 2 ? 1 : 0);
    }

}