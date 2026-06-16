package com.sorald;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.WindowConstants;

public class ResizedLabelTest {

    public static void main(String[] args) throws Exception {
        JFrame frm = new JFrame("ResizedLabel test");
        URL url = new URL("http://i.stack.imgur.com/37IMZ.jpg?s=128&g=1");
        final ImageIcon icon = new ImageIcon(url);
        JLabel label = new JLabel(icon);
        label.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                JLabel label = (JLabel) e.getComponent();
                Dimension size = label.getSize();
                Image resized = icon.getImage().getScaledInstance(size.width, size.height, Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(resized));
            }
        });
        frm.add(label);
        frm.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frm.pack();
        frm.setVisible(true);
    }
}

