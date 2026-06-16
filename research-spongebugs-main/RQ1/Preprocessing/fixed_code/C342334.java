package com.sorald;
public class C342334 {
    private static void draw(int x, int y) {
        for (int i = -x; i < y; i++) {
            System.out.print(i < 0 ? "+" : "-");
        }
    }

    // Fix the issue by adding a constructor that takes an x and y parameter
    public C342334(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Ensure that the private constructor is public to make it accessible
    public void draw() {
        draw(x, y);
    }
}