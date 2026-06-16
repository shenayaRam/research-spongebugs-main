package com.sorald;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class MPC {

    private JPanel main, left, right;
    private JFrame frame = new JFrame("MPC");
    private JSlider tempo = new JSlider(JSlider.VERTICAL, 0, 30, 15);

    public MPC() {
        left = new JPanel();
        left.setLayout(new GridLayout(4, 4, 10, 10));
        for (int i = 0; i < 16; i++) {
            JPanel panel = new JPanel();
            panel.setBorder(new LineBorder(Color.BLUE, 1));
            left.add(panel);
        }

        tempo.setMajorTickSpacing(10);
        tempo.setMinorTickSpacing(1);
        tempo.setPaintTicks(true);

        right = new JPanel();
        right.setBorder(new EmptyBorder(20, 50, 20, 20));
        right.setLayout(new BorderLayout(1, 1));
        right.add(tempo);

        main = new JPanel() {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(400, 300);
            }
        };
        main.setLayout(new BorderLayout());
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        main.add(left, BorderLayout.CENTER);
        main.add(right, BorderLayout.EAST);

        frame.add(main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MPC();
            }
        });
    }
}

