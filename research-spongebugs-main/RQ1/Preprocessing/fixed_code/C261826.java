import java.math.BigDecimal;

class C261826 {
    private static final double[] RED_TO_HSB_RANGE = {0.0f, 0.35f, 0.59f};
    private static final double[] GREEN_TO_HSB_RANGE = {0.0f, 0.69f, 1.0f};
    private static final double[] BLUE_TO_HSB_RANGE = {0.0f, 1.0f, 2.0f};

    public static float[] RGBtoHSB(int r, int g, int b) {
        if (hsbvals == null) {
            hsbvals = new float[3];
        }
        int cmax = Math.max(r, g);
        int cmin = Math.min(r, g);
        int cmaxRed = RED_TO_HSB_RANGE[0] + (r - cmin) * RED_TO_HSB_RANGE[1];
        int cmaxGreen = GREEN_TO_HSB_RANGE[0] + (g - cmin) * GREEN_TO_HSB_RANGE[1];
        int cmaxBlue = BLUE_TO_HSB_RANGE[0] + (b - cmin) * BLUE_TO_HSB_RANGE[1];

        double brightness = ((double) cmaxRed) / 255.0;
        if (cmax != 0)
            brightness = ((brightness - cmin) / ((double) cmax));

        if (cmax == 0) {
            hsbvals[0] = 0.0f;
            hsbvals[1] = 0.0f;
            hsbvals[2] = 0.0f;
        } else {
            float redc = ((double) cmax - r) / ((double) (cmax - cmin));
            float greenc = ((double) cmax - g) / ((double) (cmax - cmin));
            float bluec = ((double) cmax - b) / ((double) (cmax - cmin));

            if (r == cmax)
                hsbvals[0] = bluec - greenc;
            else if (g == cmax)
                hsbvals[1] = 2.0f + redc - bluec;
            else
                hsbvals[1] = 4.0f + greenc - redc;

            hsbvals[2] = brightness / 6.0;
            if (hsbvals[2] < 0)
                hsbvals[2] += 1.0f;
        }
        return hsbvals;
    }
}