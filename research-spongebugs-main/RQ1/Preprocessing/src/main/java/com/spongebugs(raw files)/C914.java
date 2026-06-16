package com.sorald;
import java.awt.*;
import javax.swing.*;

class GridCells {

    public static void main(String[] args) {
        Runnable r = new Runnable() {

            @Override
            public void run() {
                JOptionPane.showMessageDialog(null, new GridCellPanel());
            }
        };
        // Swing GUIs should be created and updated on the EDT
        // http://docs.oracle.com/javase/tutorial/uiswing/concurrency
        SwingUtilities.invokeLater(r);
    }
}

class GridCellPanel extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);
        render(g);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(200, 100);
    }

    public void render(Graphics g) {
        renderGrid(g, 96, 64);
    }

    private void renderGrid(Graphics g, int width, int height) {
        g.setColor(Color.white);
        for (int y = 0; y < height; y += 32) {
            for (int x = 0; x < width; x += 32) {
                g.drawRect(x, y, 32, 32);
                System.out.println("x =" + x + " y= " + y + " width= " + 
                        (x + 32 - x) + " height=" + (y + 32 - y) + 
                        " column No= " + x / 32 + " row No= " + y / 32);
            }
        }
    }
}

