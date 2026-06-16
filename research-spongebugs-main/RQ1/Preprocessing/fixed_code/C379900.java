package com.sorald;

public class C379900 {
    public boolean alwaysFalse() {
        float a = Float.MIN_VALUE;
        float b = Float.MAX_VALUE;
        
        double c = a / b;
        
        return a == c * b;
    }
}