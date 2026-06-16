package com.sorald;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.KeyStroke;

public class NoExit {

    public NoExit() {
        JFrame f = new JFrame();
        f.setLayout(new GridLayout(2, 2));
        JLabel lable = new JLabel("i will not exit for your  ALT + F4 command");
        lable.setBackground(Color.GRAY);
        lable.setOpaque(true);
        lable.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_F4, InputEvent.ALT_DOWN_MASK), "stopclose");
        lable.getActionMap().put("stopclose", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("i'm waiting ");
            }
        });
        f.add(lable);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        new NoExit();
    }

}

