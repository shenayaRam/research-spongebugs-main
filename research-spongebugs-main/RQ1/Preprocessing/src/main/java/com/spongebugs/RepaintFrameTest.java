package com.sorald;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class RepaintFrameTest extends JFrame {

    private JPanel panel = new JPanel();
    private JLabel labelOne = new JLabel("label1");
    private JLabel labelTwo = new JLabel("label2");
    private JLabel labelThree = new JLabel("label3");

    public RepaintFrameTest() {
        add(panel);
    }

    public void reapplyLabels() {
        panel.add(labelOne);
        panel.add(labelTwo);
        panel.add(labelThree);

        revalidate();
        repaint();
    }

    public static void main(String args[]) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
                }

                RepaintFrameTest frame = new RepaintFrameTest();
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(400, 400);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);

                Timer timer = new Timer(2000, new RepaintAction(frame));
                timer.setRepeats(false);
                timer.start();
            }
        });
    }

    public static class RepaintAction implements ActionListener {

        private RepaintFrameTest frame;

        public RepaintAction(RepaintFrameTest frame) {
            this.frame = frame;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            frame.reapplyLabels();
        }
    }

}

