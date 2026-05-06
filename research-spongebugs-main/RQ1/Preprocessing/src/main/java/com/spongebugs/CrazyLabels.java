package com.sorald;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;


public class CrazyLabels extends JFrame {

    public CrazyLabels() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel content = new JPanel();
        add(content);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));        

        MouseAdapter listener = new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                JLabel label = (JLabel)e.getSource();
                label.setBackground(Color.red);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                JLabel label = (JLabel)e.getSource();
                label.setBackground(UIManager.getColor("Label.background"));
            }

        };

        for (int i = 0; i < 5; i++) {
            JLabel label = new MyLabel(listener);
            label.setText("---- label ----");
            content.add(label);
        }

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {
                new CrazyLabels().setVisible(true);
            }
        });
    }

    private static class MyLabel extends JLabel {
        public MyLabel(MouseListener listener) {
            setOpaque(true);
            addMouseListener(listener);
        }
    }
}

