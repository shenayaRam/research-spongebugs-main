package com.sorald;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EventedButtonExample extends JFrame {
    private JButton simpleButton;
    private static final long serialVersionUID = 42L;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                EventedButtonExample me = new EventedButtonExample();
                me.initialize();
                me.setVisible(true);
            }
        });
    }

    void initialize() {
        simpleButton = new JButton("I am an simple, evented button!");
        CompoundEventHandler eh = new CompoundEventHandler();
        simpleButton.addActionListener(eh);
        simpleButton.addKeyListener(eh);
        getContentPane().add(simpleButton, BorderLayout.CENTER);
        pack();
    }

    class CompoundEventHandler extends KeyAdapter implements ActionListener {
        public void keyReleased(KeyEvent e) {
            int keyCode = e.getKeyCode();
            System.out.println("Key pressed: " + keyCode + " (" + KeyEvent.getKeyText(keyCode) + ")");
        }

        public void actionPerformed(ActionEvent e) {
            System.out.println("A button is pressed!");
        }
    }
}

