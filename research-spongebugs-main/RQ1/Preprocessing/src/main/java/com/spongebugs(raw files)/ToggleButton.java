package com.sorald;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.GridBagLayout;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JToggleButton;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class ToggleButton {

    public static void main(String[] args) {
        new ToggleButton();
    }

    public ToggleButton() {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
                }

                final JToggleButton b1 = new JToggleButton("Ok");
                b1.setContentAreaFilled(false);
                b1.setOpaque(true);
                b1.getModel().addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        if (b1.isSelected()) {
                            b1.setBackground(Color.BLACK);
                        } else {
                            b1.setBackground(null);
                        }
                    }
                });
                final JToggleButton b2 = new JToggleButton("Print");
                b2.setContentAreaFilled(false);
                b2.setOpaque(true);
                b2.getModel().addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        if (b2.isSelected()) {
                            b2.setBackground(Color.BLUE);
                        } else {
                            b2.setBackground(null);
                        }
                    }
                });

                ButtonGroup bg = new ButtonGroup();
                bg.add(b1);
                bg.add(b2);

                JFrame frame = new JFrame("Testing");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setLayout(new GridBagLayout());
                frame.add(b1);
                frame.add(b2);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
        });
    }

}

