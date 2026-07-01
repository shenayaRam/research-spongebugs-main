package com.sorald;

import javax.swing.JApplet;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import java.awt.Font;
import java.lang.reflect.InvocationTargetException;

public class AppletBasic extends JApplet {
    /**
     * Create the GUI. For thread safety, this method should
     * be invoked from the event-dispatching thread.
     */
    private void createGUI() {
        JLabel appletLabel = new JLabel("I'm a Swing Applet");
        appletLabel.setHorizontalAlignment(JLabel.CENTER);
        appletLabel.setFont(new Font("Serif", Font.PLAIN, 36));
        add(appletLabel);
        setSize(400, 200);
    }

    @Override
    public void init() {
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                @Override
                public void run() {
                    createGUI();
                }
            });
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("createGUI was interrupted: " + e);
        } catch (InvocationTargetException e) {
            System.err.println("createGUI didn't successfully complete: " + e);
        }
    }

    public static void main(String[] args) {
        JApplet applet = new AppletBasic();
        applet.init();

        JFrame frame = new JFrame("Applet in Frame");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(applet);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        applet.start();
    }
}