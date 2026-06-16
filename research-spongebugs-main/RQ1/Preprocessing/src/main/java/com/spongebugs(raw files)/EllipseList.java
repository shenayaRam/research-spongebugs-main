package com.sorald;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class EllipseList extends JPanel {

    private static final int D_W = 700;
    private static final int D_H = 500;
    private static final int CIRCLE_SIZE = 50;

    private List<Ellipse2D> circles;
    private double x = 0;
    private double y = 0;

    private CirclePanel circlePanel = new CirclePanel();

    public EllipseList() {
        circles = new ArrayList<>();

        JButton jbtAdd = createButton();
        JFrame frame = new JFrame();
        frame.add(jbtAdd, BorderLayout.NORTH);
        frame.add(circlePanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JButton createButton() {
        JButton button = new JButton("Add");
        button.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                circles.add(new Ellipse2D.Double(x, y, CIRCLE_SIZE, CIRCLE_SIZE));
                x += CIRCLE_SIZE * 0.75;
                y += CIRCLE_SIZE * 0.75;
                circlePanel.repaint();
            }
        });
        return button;
    }

    public class CirclePanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D)g;
            g2.setPaint(Color.RED);
            for (Ellipse2D circle : circles) {

                g2.fill(circle);
            }
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(D_W, D_H);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new EllipseList();
            }
        });
    }
}

