package com.sorald;
public class C78604{

    private int b;

    public C78604(int b) {
        this.b = b; // Initialize with a value
    }

    public static void a(int b){
        if(b<0)
           return;

        System.out.println(b);

        // Ensure the loop condition is correctly set to ensure that only positive numbers are processed
        while (b >= 0) {
            System.out.println(b);
            b--; // Decrement b in each iteration
        }
    }

}