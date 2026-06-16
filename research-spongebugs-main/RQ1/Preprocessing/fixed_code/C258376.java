package com.sorald;

public class C258376 {
    // <end issue>

    public static void draw(int w, char c) {
        draw(w, 0, c);
    }

    public static void draw(int W, int s, char c) {
        stars(W, s,c);
        if (W > 2) {
           draw(W - 2, s + 1, c);
           stars(W, s,c);
        }
    }

    private static void stars(int n, int s, char c) {
        if (s > 0) {
           System.out.print(" ");
           stars(n, s - 1, c);
        } else if (n > 0) {
           System.out.print(c);
           stars(n - 1, s, c);
        } else {
           System.out.println();
        }
    }

}