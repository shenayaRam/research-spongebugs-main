package com.sorald;

import java.util.*;

public class C64492 {
    private List<int[]> pointsX;
    private List<int[]> pointsY;

    public C64492() {
        // Initialize pointX and pointsY as lists
        this.pointsX = new ArrayList<>();
        this.pointsY = new ArrayList<>();
    }

    // Add a point to pointX
    public void addPoint(int x, int y) {
        pointsX.add(new int[]{x, y});
    }

    // Add a point to pointsY
    public void addPoint(int x, int y) {
        pointsY.add(new int[]{x, y});
    }

    // Get all points from both lists
    public List<int[]> getAllPoints() {
        return new ArrayList<>(Arrays.asList(pointsX, pointsY));
    }
}