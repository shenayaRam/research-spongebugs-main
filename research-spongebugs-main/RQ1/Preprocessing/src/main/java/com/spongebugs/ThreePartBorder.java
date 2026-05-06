package com.sorald;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.swing.border.*;

public class ThreePartBorder {

    public static void main(String[] args) {
        final BufferedImage bi = new BufferedImage(
                400, 100, BufferedImage.TYPE_INT_RGB);
        Runnable r = new Runnable() {

            @Override
            public void run() {
                JLabel l = new JLabel(new ImageIcon(bi));
                Border twoPartBorder = new CompoundBorder(
                        new EmptyBorder(15, 15, 15, 15),
                        new EtchedBorder());
                Border threePartBorder = new CompoundBorder(
                        twoPartBorder,
                        new EmptyBorder(15, 15, 15, 15));
                l.setBorder(threePartBorder);

                JFrame f = new JFrame("Three Part Border");
                f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                f.setContentPane(l);
                f.pack();
                f.setLocationByPlatform(true);
                f.setVisible(true);
            }
        };
        SwingUtilities.invokeLater(r);
    }
}

