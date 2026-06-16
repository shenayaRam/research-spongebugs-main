package com.sorald;

public class C169069 {
    public static void main(String[] args) {
        int result = 20;
        
        // Next try with int x = 1;
        result = x < 0 ? (y = 10) : (y = 20);
        
        System.out.println(result);
    }
}