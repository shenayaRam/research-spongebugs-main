package com.sorald;
import java.util.Arrays;

public class C290065 {
    private C290065() {
        // No action needed here
    }

    public static void main(String[] args) {
        if (someMethod() == "hello") {
            System.out.println("Hello, World!");
        } else {
            System.out.println("No 'hello' returned.");
        }
    }

    private static String someMethod() {
        return new String("hello"); 
        // the object "hello"'s reference is pushed on to the stack. Which is then retrieved by the caller method.
    }
}