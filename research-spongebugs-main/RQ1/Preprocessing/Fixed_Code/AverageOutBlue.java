package com.sorald;

import java.awt.Color;
import java.awt.image.BufferedImage;

public final class AverageOutBlue {
    public static final double AVG_FACTOR = 1d / (4d * 255d);

    private AverageOutBlue() {
    }

    public static BufferedImage processImage(final BufferedImage src) {
        final int w = src.getWidth();
        final int h = src.getHeight();

        final BufferedImage out = new BufferedImage(w / 2, h / 2, src.getType());

        for (int i = 0; i < w; i += 2) {
            for (int j = 0; j < h; j += 2) {
                final Color color = avgColor(src, i, j);
                out.setRGB(i / 2, j / 2, color.getRGB());
            }
        }

        return out;
    }

    private static Color avgColor(final BufferedImage src, final int i, final int j) {
        final Color c1 = new Color(src.getRGB(i, j));
        final Color c2 = new Color(src.getRGB(i + 1, j));
        final Color c3 = new Color(src.getRGB(i + 1, j));
        final Color c4 = new Color(src.getRGB(i + 1, j + 1));

        final double r = (c1.getRed() + c2.getRed() + c3.getRed() + c4.getRed()) * AVG_FACTOR;
        final double g = (c1.getGreen() + c2.getGreen() + c3.getGreen() + c4.getGreen()) * AVG_FACTOR;

        return new Color((float) r, (float) g, 0f);
    }
}