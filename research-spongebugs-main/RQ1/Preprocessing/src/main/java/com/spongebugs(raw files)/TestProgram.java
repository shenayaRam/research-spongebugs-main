package com.sorald;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.Point;
import java.awt.Rectangle;
import javax.swing.JLabel;
import javax.swing.JWindow;

public class TestProgram extends JWindow {

    public static void main(String[] args) throws Exception {
        TestProgram window = new TestProgram();
        window.setVisible(true);

        Dimension windowDim = window.getSize();
        int steps = 20;
        for (int i = 0; i < steps; i++) {
            window.setAlwaysOnTop(true);
            window.setAlwaysOnTop(false);
            Point p = window.getLocation();
            window.setLocation(p.x, p.y - windowDim.height / steps);
            Thread.sleep(100);
        }
        for (int i = 0; i < 10; i++) {
            window.setAlwaysOnTop(true);
            window.setAlwaysOnTop(false);
            Thread.sleep(100);
        }
        for (int i = 0; i < steps; i++) {
            window.setAlwaysOnTop(true);
            window.setAlwaysOnTop(false);
            Point p = window.getLocation();
            window.setLocation(p.x, p.y + windowDim.height / steps);
            Thread.sleep(100);
        }
        window.dispose();
    }

    public TestProgram() {
        setSize(200, 100);
        Rectangle scrDim = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        setLocation(scrDim.x + scrDim.width - getSize().width, scrDim.y + scrDim.height);

        JLabel msg = new JLabel("Your Message");
        msg.setHorizontalAlignment(JLabel.CENTER);
        msg.setVerticalAlignment(JLabel.CENTER);
        getContentPane().add(msg);
        getContentPane().setBackground(Color.red);
    }
}

