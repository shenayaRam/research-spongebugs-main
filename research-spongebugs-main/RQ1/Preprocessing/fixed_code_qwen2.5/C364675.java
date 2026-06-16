package com.sorald;

import java.util.function.Function;

public class C364675 {
    public static void main(String[] args) {
        // Fix constructor declaration (CODE_SMELL, major)
        Function<String, String> f = s -> "Hello";
        
        // Fix assignment to a local variable (CODE_SMELL, minor)
        String result = f.apply("Hello");
        
        System.out.println(result);
    }
}