package com.sorald;
public class C395531 {
private int X; // Private field to store the initial value

public static int solution(int X, int Y, int D) {
    // Initialize the private field with the provided values
    this.X = X;

       return (int)Math.round((Y - X) / (double)D);

    }
}