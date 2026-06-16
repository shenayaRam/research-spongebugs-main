package com.sorald;
import java.awt.*;
import javax.swing.*;

class SliderTicks {

    public static void main(String[] args) {
        Runnable r = new Runnable() {

            @Override
            public void run() {
                JSlider sliderInterior = new JSlider(JSlider.HORIZONTAL, -100, 100, 0);
                sliderInterior.setMinorTickSpacing(5);
                sliderInterior.setMajorTickSpacing(10);
                sliderInterior.setPaintTicks(true);

                JOptionPane.showMessageDialog(null, sliderInterior);
            }
        };
        // Swing GUIs should be created and updated on the EDT
        // http://docs.oracle.com/javase/tutorial/uiswing/concurrency
        SwingUtilities.invokeLater(r);
    }
}

