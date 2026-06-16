package com.sorald;

class C107176{
    public static int roundWeirdly(double value){
        if ((double)value - (int)value >= 0.6) {
            return (int)value + 1;
        } else {
            return (int)value;
        }
    }
}