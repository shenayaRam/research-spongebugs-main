package com.sorald;
import java.util.Arrays;

public class C36030 {
    private String result; // Private constructor to hide the implicit public one. (CODE_SMELL, major)

    public C36030(String result) {this.result = result;} // Add a private constructor

    static void a(String result) {
        System.out.println(result);
    }

    public static void main(String[] args) {
        String input = "Hello";
        C36030 instance = new C36030(input); // Correct way to create an instance
        instance.a("This is the output of a");
    }
}