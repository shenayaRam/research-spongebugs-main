package com.sorald;


import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class TicTacToe implements Runnable {

    private JFrame frame;

    private List<DrawingPanel> drawingPanels;

    public TicTacToe() {
        this.drawingPanels = new ArrayList<>();
    }

    @Override
    public void run() {
        frame = new JFrame();
        frame.setTitle("Ultimate Tic Tac Toe");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                exitProcedure();
            }
        });

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(3, 3, 10, 10));
        for (int i = 0; i < 9; i++) {
            DrawingPanel drawingPanel = new DrawingPanel();
            mainPanel.add(drawingPanel);
            drawingPanels.add(drawingPanel);
        }


        frame.add(mainPanel);
        frame.pack();
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    private void exitProcedure() {
        frame.dispose();
        System.exit(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new TicTacToe());
    }

    public class DrawingPanel extends JPanel {

        private static final long serialVersionUID = -3774580797998095321L;

        public DrawingPanel() {
            this.setPreferredSize(new Dimension(170, 170));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.setColor(Color.WHITE);
            g.fillRect(0, 0, getWidth(), getHeight());

            Graphics2D g2d = (Graphics2D) g;

            g2d.setStroke(new BasicStroke(5.0F));
            Rectangle r = new Rectangle(0, 0, getWidth(), getHeight());

            int sectionWidth = r.width / 3;
            int sectionHeight = r.height / 3;

            g2d.setColor(Color.BLACK);
            g2d.drawLine(r.x, r.y + sectionHeight, 
                    r.x + r.width, r.y + sectionHeight);
            g2d.drawLine(r.x, r.y + sectionHeight + sectionHeight, 
                    r.x + r.width, r.y + sectionHeight + sectionHeight);
            g2d.drawLine(r.x + sectionWidth, r.y, r.x + sectionWidth, 
                    r.y + r.height);
            g2d.drawLine(r.x + sectionWidth + sectionWidth, r.y, 
                    r.x + sectionWidth + sectionWidth, r.y + r.height);
        }

    }
}

