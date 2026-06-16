package com.sorald;
public class C228891 {
    private C228891(long n, long k) {
        if (k == 0 || n == k)
            return 1;

        return Combinatory(n - 1, k) + Combinatory(n - 1, k - 1); 
    }
}