package com.sorald;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class C206195 {
    public static void main(String[] args) throws Exception {
        Object x = new String();
// <end issue>

        List<String> list = Arrays.asList("Hello", "World");
        test(list);

        // Uncomment the following line to trick the compiler
        // test((String)x);
        // test((Object)y);
    }

    public static void test(List<String> s) {
        System.out.println("in list");
    }

    public static void test(Object o) {
        System.out.println("in object");
    }
}