package com.sorald;

import java.awt.Container;
import java.awt.Dimension;

public class CSize {
    private Dimension k = new Dimension(h, w);
    
    // Fix the line below by calling setDefiniteSize instead of setting the maximum and minimum sizes
    public static void setDefiniteSize(Container c, int h, int w) {
        c.setPreferredSize(k); // Call the method to set the preferred size
    }
}