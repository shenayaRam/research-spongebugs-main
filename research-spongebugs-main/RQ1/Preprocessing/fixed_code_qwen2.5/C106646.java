package com.sorald;
public class C106646 {
    public static void main(String[] args) {
        int first = 1;
        int second = 2;
        double product = first / second; // this will be 0
        double product2 = (double) first / second; // this will be 0.5
    }
}