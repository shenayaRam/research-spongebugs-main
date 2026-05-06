package com.sorald;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

class SpeedOfGetMousePosition {

    int count;
    int xCount = 0;
    Thread t;

    SpeedOfGetMousePosition() {
        Runnable r1 = new Runnable() {

            @Override
            public void run() {
                while (true) {
                    Point point = MouseInfo.getPointerInfo().getLocation();
                    xCount += point.x;
                    count++;
                }
            }
        };
        t = new Thread(r1);
        t.start();

        Runnable r = new Runnable() {

            @Override
            public void run() {
                final JLabel l = new JLabel("Count..");

                ActionListener al = new ActionListener() {

                    int lastCount;

                    @Override
                    public void actionPerformed(ActionEvent e) {
                        int temp = count;
                        int num = temp-lastCount;
                        lastCount = temp;
                        l.setText("Count: " + num);
                    }
                };
                Timer timer = new Timer(1000,al);
                timer.start();

                JOptionPane.showMessageDialog(null, l);
            }
        };

        // Swing GUIs should be created and updated on the EDT
        // http://docs.oracle.com/javase/tutorial/uiswing/concurrency
        SwingUtilities.invokeLater(r);
    }

    public static void main(String[] args) {
        new SpeedOfGetMousePosition();
    }
}

