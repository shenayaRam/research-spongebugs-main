package com.sorald;

private C359626(int x){
    if(x<=1) {
        throw new IllegalArgumentException("Input must be a positive integer.");
    }
}

public class C359626{
public static boolean isPrime (int x){
    for(int i=2;i<x;i++){
        if(x%i==0){
            return false;
        }
    }
    return true;
}