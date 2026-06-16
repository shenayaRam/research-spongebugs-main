package com.sorald;
public class C15994 {

    // <end issue>

    private static int mod(int a, int b) {
        int c = a % b;
        return (c < 0) ? c + b : c;
    }

    private static void spaces(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(" ");
        }
    }

    private static void diamond() {
        System.out.print("*");
    }

    private static void newLine() {
        System.out.println();
    }
}