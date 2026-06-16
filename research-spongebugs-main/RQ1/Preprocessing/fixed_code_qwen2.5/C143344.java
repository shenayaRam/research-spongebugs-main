package com.sorald;

public class C143344 {
    private C143344() {
        System.out.println("B mStaPro()"); // <end issue>
    }

    static protected void mStaPro() { System.out.println("B mStaPro()"); }
}