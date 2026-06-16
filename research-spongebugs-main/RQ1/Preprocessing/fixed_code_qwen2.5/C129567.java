package com.sorald;

import java.util.*;

public class C129567 {
    public C129567(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Size cannot be negative");
        }
        this.size = size;
        System.out.println("size in changeIt is " + size);
    }

    static void changeIt(int size) 
    {
        size = size + 200;
        System.out.println("size in changeIt is " + size);
    }
}