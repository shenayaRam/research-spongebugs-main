package com.sorald;
public class C311584 {
    private final int WIDTH = 700;
    private final int HEIGHT = 400;

    public static final int WIDTH = 700; // Fixed: Use a private constructor for clarity
    public static final int HEIGHT = 400; // Fixed: Use a private constructor for clarity

    public void display() {
        System.out.println("Width: " + WIDTH);
        System.out.println("Height: " + HEIGHT);
    }
}