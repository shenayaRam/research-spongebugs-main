package com.sorald;

import java.util.Arrays;
import java.util.List;

public class C64500 {
    private int[] pointX; // Remove this unused "pointX" private field. (CODE_SMELL, major)

    public void addPoint(int x) {
        if (pointX == null || pointX.length < 100) {
            pointX = new int[100];
        }
        pointX[pointX.length - 1] = x;
    }

    public int getPointX() {
        return pointX != null ? pointX[pointX.length - 1] : -1;
    }

    public static void main(String[] args) {
        C64500 c64500 = new C64500();
        c64500.addPoint(5);
        System.out.println("Point X: " + c64500.getPointX());
        // Add more points as needed
    }
}