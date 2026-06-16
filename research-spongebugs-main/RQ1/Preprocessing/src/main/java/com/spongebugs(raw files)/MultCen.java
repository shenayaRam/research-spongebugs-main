package com.sorald;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MultCen extends JFrame {

    public static void main(String args[]) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                MultCen e = new MultCen();
                e.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                e.setVisible(true);
                e.pack();
            }
        });

    }

    JTextField t1 = new JTextField(10);
    JTextField t2 = new JTextField(10);
    JButton b = new JButton("Okay");
    JButton c = new JButton("Clear");
    JLabel lab = new JLabel();
    DefaultListModel m = new DefaultListModel();

    public MultCen() {

        JPanel topPanel = new JPanel(new GridLayout(2, 2, 0, 5));
        JLabel l = new JLabel("Enter a number :");
        JLabel l1 = new JLabel("How many times :");
        topPanel.add(l);
        topPanel.add(t1);
        topPanel.add(l1);
        topPanel.add(t2);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(b);
        buttonPanel.add(c);
        buttonPanel.setBorder(new EmptyBorder(10, 0, 10, 0));

        JList list = new JList();
        JScrollPane scroll = new JScrollPane(list);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setPreferredSize(new Dimension(300, 300));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(scroll, BorderLayout.SOUTH);
        panel.setBorder(new EmptyBorder(10, 15, 10, 15));

        getContentPane().add(panel);

    }
}

