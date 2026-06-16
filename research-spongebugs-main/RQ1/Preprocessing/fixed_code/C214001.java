package com.sorald;

import java.util.function.Function;
import java.util.stream.Collectors;

public class C214001 {
    private int age;
    
    public C214001(int a) {
        this.age = a;
    }
    
    public static boolean checkStatus(int a) {
        return a == 10;
    }
}

class Main {
    public static void main(String[] args) {
        C214001 obj = new C214001(5);
        
        Function<Integer, Boolean> function = C214001::checkStatus;
        boolean result = function.apply(obj.age);
        System.out.println("Check status for age: " + result);
    }
}