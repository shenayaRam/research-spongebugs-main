package com.sorald;

public class C310058 {

    private static double[] WEIGHTS = { 0.2989, 0.5870, 0.1140 };

    public static int[] getRGB(int gray) {
        int[] rgb = new int[3];

        for (int i = 0; i < 3; i++) {
            double weight = WEIGHTS[i];
            // The rest is already handled by the loop
            double newValue = gray / weight;
            rgb[i] = (int) newValue;

            if (rgb[i] < 256)
                return rgb; // Successfully distributed all of gray, return it

            // Not quite there, cut it...
            rgb[i] = 255;
            // And distribute the remaining on the rest of the RGB components:
            gray -= (int) (255 * weight);
        }

        return rgb;
    }
}