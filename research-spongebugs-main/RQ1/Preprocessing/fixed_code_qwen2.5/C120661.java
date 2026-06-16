package com.sorald;

public class C120661 {
    // <end issue>

    public static double cubeVolume(double sideLength) {
        double volume = 0;
        if (sideLength >= 0) {
            volume = sideLength * sideLength * sideLength;
        }
        return volume;
    }
}