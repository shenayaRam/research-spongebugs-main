package com.sorald;
public class C105206{
public long factorial(int n) {
    return n == 0 ? 1L : n * factorial(n-1);
}

}
