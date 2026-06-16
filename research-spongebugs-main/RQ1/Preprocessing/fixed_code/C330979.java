package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C330979 {
    public static String printStrings(String a, int count) {
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < count; i++) {
            result.append(a);
            
            if (i != (count - 1)) {
                result.append(" ");
            }
        }
        
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(printStrings("abc", 5));
    }
}