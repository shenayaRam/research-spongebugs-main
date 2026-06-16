package com.sorald;
public class C173405 {
    public static void main(String[] args) {
        Integer o = new Integer(42);
        String s = (String) o;  // compiles, but throws ClassCastException at runtime

        System.out.println(s);  // Output: "42"
    }
}