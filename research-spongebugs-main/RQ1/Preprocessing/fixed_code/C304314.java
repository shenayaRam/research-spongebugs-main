package com.sorald;
import java.util.*;

public class C304314 {
    private int[] flp;

    public C304314() {
        // Your implementation here
    }

    // Output must be clean Java code that compiles.
    // First character must be: package, import, or class.

    public static void flip(int[] flp) {
        System.out.println("This is the flip method");

        int e = flp.length - 1;
        for (int i = 0; i < flp.length / 2; i++) {

            int temp = flp[i];
            flp[i] = flp[e];
            flp[e] = temp;
            e--;

        }

        for (int i = 0; i < flp.length; i++) {
            System.out.println("Index" + (i) + " :" + flp[i]); 
        }
    }
}