package com.sorald;

public class C68154 {

    // Corrected the class name from "C68154" to "Stars"
    public static void draw(int W) {
        Stars(W);
    }

    private static void Stars(int W, int s) {
        if (s > 0) {
            System.out.print(" ");
            Stars(W, s - 1);
        } else if (W > 2) {
            Stars(W - 2, s + 1);
            Stars(W, s);
        }
    }
}

public class Stars extends C68154 {
}