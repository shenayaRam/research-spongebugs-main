package com.sorald;

public class C188246 {
    public static void main(String[] args) throws Exception {
        String input = "123";
        System.out.println(input.matches("^\\d+(?:[\\.\\,]\\d+)?$"));
        
        input = "123.123";
        System.out.println(input.matches("^\\d+(?:[\\.\\,]\\d+)?$"));
        
        input = "123,123";
        System.out.println(input.matches("^\\d+(?:[\\.\\,]\\d+)?$"));
        
        input = "123..123";
        System.out.println(input.matches("^\\d+(?:[\\.\\,]\\d+)?$"));
    }
}