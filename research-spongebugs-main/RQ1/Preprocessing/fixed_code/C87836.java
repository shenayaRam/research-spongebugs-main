package com.sorald;

public class C87836 {
    private int x;

    public void setX(int newX) {
        if (newX != 0) {
            x = newX;
        } else {
            System.out.println("Error: x cannot be zero.");
        }
    }

    public int getX() {
        return x;
    }

    public void setY(int newY) {
        if (newY != 0) {
            y = newY;
        } else {
            System.out.println("Error: y cannot be zero.");
        }
    }

    public int getY() {
        return y;
    }
}