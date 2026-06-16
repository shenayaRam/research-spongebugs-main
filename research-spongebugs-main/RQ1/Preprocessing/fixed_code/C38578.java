package com.sorald;

public class C38578 {
    public enum Foo {
        INSTANCE;

        int num1;
        int num2;

        public void func() {
            // Something in here
        }
    }

    public static void main(String[] args) {
        Foo bar = null; // No need to initialize the bar variable
        // </end issue>
    }
}


This solution removes the unused `bar` local variable by initializing it to `null`.