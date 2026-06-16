package com.sorald;
import java.awt.event.*;
import javax.swing.*;

public class TestShiftCtrlSpace {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
            public void run() {
                JFrame frame = new JFrame();
                JPanel panel = (JPanel)frame.getContentPane();
                InputMap im = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
                im.put(KeyStroke.getKeyStroke("shift ctrl pressed SPACE"), "scs");
                panel.getActionMap().put("scs", new AbstractAction(){
                    public void actionPerformed(ActionEvent e) {
                        System.out.println("Shift + Ctrl + Space");
                    }
                });
                frame.setSize(300, 300);
                frame.setLocationByPlatform(true);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            }
        });
    }
}

