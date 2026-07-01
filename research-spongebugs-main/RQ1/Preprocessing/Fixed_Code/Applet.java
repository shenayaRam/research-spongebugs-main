package com.sorald;

import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import static java.util.concurrent.TimeUnit.MILLISECONDS;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Applet extends JFrame {

    public static final int WINDOW_SIZE = 400;
    public static final int UPDATE_DELAY = 20;

    private static final long serialVersionUID = 1L;

    private transient ScheduledExecutorService timer = Executors.newScheduledThreadPool(1);

    public static void main(String[] args) {
        new Applet();
    }

    public Applet() {
        super("Complex Viewing Frame");
        setSize(WINDOW_SIZE, WINDOW_SIZE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setFocusable(true);
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent key) {
                System.out.println("Key pressed.");
            }
        });
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent mouse) {
                System.out.println("Mouse clicked.");
            }
        });
        panel.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent mouse) {
                System.out.println("Mouse dragged.");
            }
        });
        add(panel);
        panel.requestFocus();

        setVisible(true);

        timer.scheduleAtFixedRate(this::repaint, 0, 200, MILLISECONDS);
    }

    @Override
    public void paint(Graphics graphics) {
        super.paint(graphics);
    }
}