package com.sorald;

import java.util.Arrays;
import java.util.List;

public class C144539 {
    private C144539() {
        throw new RuntimeException("Cannot instantiate");
    }

    public static boolean s(int a, int b) {
        int n = a * b;
        if (a == 0)
            n = b;
        if(b == 0)
            n = a;
        
        for (int i = 10; i < 21; i++) {
            if( n % i == 0 )
                return true;
        }
        return false;
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 5, 7, 9);
        for (int number : numbers) {
            System.out.println(number + " is a divisor of " + s(21, number));
        }
    }
}