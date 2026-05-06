package com.sorald;
public class C51555{
public float power(final float base, final int power) {
    float result = 1;
    for( int i = 0; i < power; i++ ) {
        result *= base;
    }
    return result;
}

}
