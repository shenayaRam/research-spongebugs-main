package com.sorald;

public class C153386 {
    Integer a = new Integer(5);
    // <end issue>
    Integer b = a;
    Integer c = b;

    public static void main(String[] args) {
        System.out.println(a); // <start issue>
        System.out.println(b); // <start issue>
        System.out.println(c); // <start issue>
    }
}