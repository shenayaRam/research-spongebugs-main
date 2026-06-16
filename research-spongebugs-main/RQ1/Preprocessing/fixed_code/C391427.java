package com.sorald;

class Jug {
    private static final int MAX_JUG1 = 50; // Default maximum capacity of jug1
    private int jug1, jug2; // stores the current amount of water in the jugs.

    public Jug() {
        // Your constructor stuff
    }

    public static void setMaxJug1(int m) {
        MAX_JUG1 = m;
    }
}