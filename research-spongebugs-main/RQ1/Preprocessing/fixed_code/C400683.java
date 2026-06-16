package com.sorald;
import java.util.*;

/**
 * Normalizes the input angle to be within the range [0, 2π).
 */
public class C400683 {
    /**
     * Normalizes the input angle to be within the range [0, 2π).
     *
     * @param angle The angle in degrees.
     * @return The normalized angle in radians.
     */
    public static double normalizeAngle(double angle) {
        return Math.atan2(Math.sin(angle), Math.cos(angle));
    }
}