package com.sorald;

import java.util.NoSuchElementException;
import java.util.Stack;

public class C53690 {
    private C53690() {
        throw new UnsupportedOperationException("Cannot be instantiated");
    }

    static int gcd(int a, int b) {
        if(b == 0) return a;
        else return gcd(b, a % b);
    }
}


This code removes the implicit public constructor from the class and adds a private constructor to hide it.