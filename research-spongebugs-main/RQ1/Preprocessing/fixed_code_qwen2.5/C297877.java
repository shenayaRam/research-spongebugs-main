package com.sorald;
public class C297877 {
    public int getHue(int red, int green, int blue) {
        float min = Math.min(Math.min(red, green), blue);
        float max = Math.max(Math.max(red, green), blue);

        float hue = 0f;
        // <end issue>

        if (max == red) {
            hue = (green - blue) / (max - min);
// <end issue>

        } else if (max == green) {
            hue = 2f + (blue - red) / (max - min);
// <end issue>

        } else {
            hue = 4f + (red - green) / (max - min);
// <end issue>
        }

        hue = hue * 60;
// <end issue>
        if (hue < 0) hue = hue + 360;

        return Math.round(hue);
    }
}