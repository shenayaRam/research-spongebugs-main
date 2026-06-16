package com.sorald;
public class C304314{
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
