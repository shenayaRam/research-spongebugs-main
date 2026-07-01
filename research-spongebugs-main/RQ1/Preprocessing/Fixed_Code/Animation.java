package com.sorald;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Animation extends JPanel {
    private static final long serialVersionUID = 1L;

    Animation() {
        this.setSize(320, 240);
        this.setBackground(new java.awt.Color(102, 255, 102));
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Game");
        frame.setVisible(true);
        frame.setSize(320, 240);
        frame.setResizable(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Animation a = new Animation();
        frame.getContentPane().add(a);
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                System.err.println("Error: Thread Interrupted.");
                break;
            }
        }
    }
}