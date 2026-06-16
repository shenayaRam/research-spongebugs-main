package com.sorald;
import java.awt.Color;
import java.lang.reflect.InvocationTargetException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class HsbBackground {

    public static void main(String[] args) throws Exception {
        new HsbBackground();
    }

    private JPanel jPanel1 = new JPanel();

    public HsbBackground() throws InvocationTargetException, InterruptedException {

        SwingUtilities.invokeAndWait(new Runnable() {

            @Override
            public void run() {
                JFrame jFrame = new JFrame();
                jFrame.setContentPane(jPanel1);
                jFrame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                jFrame.setSize(400, 300);
                jFrame.setVisible(true);
            }
        });

        animate();

    }

    public void animate() {

        for (float i = .001f; i < 1f; i += .001f) {

            final float j = i;

            SwingUtilities.invokeLater(new Runnable() {

                @Override
                public void run() {
                    jPanel1.setBackground(Color.getHSBColor(j, .53f, .97f));
                }
            });

            try {
                Thread.sleep(5L);
            } catch (InterruptedException ex) {

            }
            System.out.println(i);

        }

    }

}

