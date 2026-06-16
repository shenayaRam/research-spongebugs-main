package com.sorald;

public class C113891 {
    public float getAltitude(float mapzoom) {
        float firstPartOfEq = (float)(0.05 * ((591657550.5 / Math.pow(2, (mapzoom - 1)))) / 2);
        // <end issue>

        googleearthaltitude = (firstPartOfEq) * ((float) (Math.cos(Math.toRadians(85.362 / 2)))/(float) (Math.sin(Math.toRadians(85.362 / 2))));
        // <end issue>

        return googleearthaltitude;
    }
}