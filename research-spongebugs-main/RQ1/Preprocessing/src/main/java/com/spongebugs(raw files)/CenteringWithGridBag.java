package com.sorald;
import java.awt.GridBagLayout;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class CenteringWithGridBag {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
            public void run() {
                JPanel gridBagPanel = new JPanel(new GridBagLayout());
                gridBagPanel.setBorder(new TitledBorder("JPanel with GridBagLayout"));

                JPanel innerPanel = new JPanel();
                innerPanel.setBorder(new TitledBorder("JPanel Wrap"));
                innerPanel.add(new JButton("Button"));
                gridBagPanel.add(innerPanel);

                JFrame frame = new JFrame("GridBagLayout Test");
                frame.add(gridBagPanel);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
        });
    }
}

