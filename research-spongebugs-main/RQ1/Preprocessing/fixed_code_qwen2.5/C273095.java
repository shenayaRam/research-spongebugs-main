package com.sorald;

class TimePass {
    private static void main() {
        for (int a = -1; a <= 5; a++) {
            for (int b = 5; b >= a; b--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}