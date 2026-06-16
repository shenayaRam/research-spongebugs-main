package com.sorald;

import java.util.Arrays;
import java.util.List;

public class C273866 {
    private C273866() {}

    public static void println(String msg){
        System.out.println(msg);
    }

    public static void main(String[] args) {
        String message = "Hello, World!";
        List<String> strings = Arrays.asList("This is a list", "Another string");
        Console.log(message);
        strings.forEach(System.out::println);
    }
}