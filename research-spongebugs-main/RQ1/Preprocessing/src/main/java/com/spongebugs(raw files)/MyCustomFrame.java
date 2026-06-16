package com.sorald;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

// Don't extend frame, just use an instance
//public class MyCustomFrame extends JFrame {
public class MyCustomFrame {

    private JFrame frame;
    private JButton button;
    private JLabel label;
    private JPanel panel;
    // better to override the preferred size of the component of interest
    final int GAME_WIDTH = 300;
    final int GAME_HEIGHT = 100;

    public MyCustomFrame() {
        createComponents();
        // better to override the preferred size of the component of interest
        //setSize(GAME_WIDTH, GAME_HEIGHT);
    }

    private void createComponents() {
        // compilation error!  createPanel() does not return anything..
        //JPanel panel = new createPanel();
        createPanel();
        // create the frame!
        createFrame();
    }

    private void createPanel() {
        // creates a local instance
        //JPanel panel = new JPanel();
        panel = new JPanel() {

            /* override the preferred size of the component of interest */
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(GAME_WIDTH, GAME_HEIGHT);
            }
        };
        panel.setBackground(Color.RED);
        button = new JButton("Push Me");
        label = new JLabel("This is a label");
        panel.add(button);
        panel.add(label);
    }

    private void createFrame() {
        // create a local instance of a JFrame that goes out of scope at end
        // of method..
        //JFrame frame = new JFrame();
        frame = new JFrame("My first frame");
        // add the panel to the frame!
        frame.add(panel);
        // better to use DISPOSE_ON_CLOSE
        //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        // a good way to position a GUI
        frame.setLocationByPlatform(true);
        // this was trying to add a JFrame to another JFrame
        //add(frame);
        frame.pack();
    }

    public final JFrame getFrame() {
        return frame;
    }

    public static void main(String[] args) {
        Runnable r = new Runnable() {

            @Override
            public void run() {
                MyCustomFrame myFrame = new MyCustomFrame();
                JFrame frame = myFrame.getFrame();
                frame.setVisible(true);
            }
        };
        // Swing GUIs should be created and updated on the EDT
        // http://docs.oracle.com/javase/tutorial/uiswing/concurrency
        SwingUtilities.invokeLater(r);
    }
}

