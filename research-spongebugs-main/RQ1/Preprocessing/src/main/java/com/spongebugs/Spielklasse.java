package com.sorald;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Spielklasse implements Runnable {

    private static final Insets baseInsets = 
            new Insets(10, 20, 10, 20);

    @Override
    public void run() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new FlowLayout());

        JPanel page = new JPanel();
        page.setLayout(new GridBagLayout());

        int gridy = 0;

        for (int i = 0; i < 5; i++) {
            JLabel label = new JLabel();
            label.setText("Label " + i + ":");
            addComponent(page, label, 0, gridy, 
                    1, 1, baseInsets, GridBagConstraints.LINE_START, 
                    GridBagConstraints.HORIZONTAL);

            JTextField textField = new JTextField(20);
            addComponent(page, textField, 1, gridy++, 
                    1, 1, baseInsets, GridBagConstraints.LINE_START, 
                    GridBagConstraints.HORIZONTAL);
        }

        mainPanel.add(page);
        JScrollPane scrollPane = new JScrollPane(mainPanel);

        JFrame frame = new JFrame("Spielklasse");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(scrollPane);
        frame.pack();
        frame.setVisible(true);
    }

    private void addComponent(Container container, Component component,
            int gridx, int gridy, int gridwidth, int gridheight, 
            Insets insets, int anchor, int fill) {
        GridBagConstraints gbc = new GridBagConstraints(gridx, gridy,
                gridwidth, gridheight, 1.0D, 1.0D, anchor, 
                fill, insets, 0, 0);
        container.add(component, gbc);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Spielklasse());

    }

}

