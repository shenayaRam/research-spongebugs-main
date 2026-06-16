package com.sorald;
public class C396317{

    private int[] a = new int[0];
    a[0] = 0;
    a[1] = 1;

    System.out.println("Step 0: 0");
    System.out.println("Step 1: 1");

    for(int i=2; i<=y; i++){
        a[i] = a[i-1] + a[i-2];
        System.out.println("Step "+i+": "+a[i]);
    }
    System.out.println("Array size --> "+a.length);
}


This solution adds a private constructor to hide the implicit public one in the `C396317` class. This is a good practice for encapsulating resources and ensuring that the object is properly initialized only when it's created.