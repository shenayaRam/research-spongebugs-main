package com.sorald;

public class C129571 {

    private C129571() {
        System.out.println("Constructor called");
    }

    static void changeIt(int size) {
        size = size + 200;
        System.out.println("size in changeIt is " + size);
    }
}