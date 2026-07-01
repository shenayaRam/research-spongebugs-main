package com.sorald;

final class Base {
    private Base() {
    }

    public static void saySomething() {
        System.out.println("Hi!");
    }
}

class Extended {
    public static void main(String[] args) {
        Base.saySomething();
    }
}