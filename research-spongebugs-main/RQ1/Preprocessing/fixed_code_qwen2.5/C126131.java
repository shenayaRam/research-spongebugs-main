package com.sorald;

import javax.swing.*;
import java.awt.event.*;

class MyGui1 extends JFrame implements ActionListener {
    private JButton b1, b2;
    public MyGui1() {
        setVisible(true);
        setSize(1000, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        b1 = new JButton("Enable");
        b1.setBounds(10, 10, 100, 100);
        add(b1);

        b2 = new JButton("on");
        b2.setBounds(110, 110, 100, 100);
        add(b2);

        add(b1);
        b1.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            b2.setEnabled(false);
            b2.setText("off");
        }
    }

    public static void main(String[] args) {
        MyGui1 m = new MyGui1();
    }
}