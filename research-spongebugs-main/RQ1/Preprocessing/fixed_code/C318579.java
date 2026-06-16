package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C318579{
    private double x1;
    private double y1;

    public C318579(double x1, double y1) {
        this.x1 = x1;
        this.y1 = y1;
    }


    static double calcDistance(double x1, double y1, double x2, double y2) {
        return Math.hypot(x2 - x1, y2 - y1);
    }
}