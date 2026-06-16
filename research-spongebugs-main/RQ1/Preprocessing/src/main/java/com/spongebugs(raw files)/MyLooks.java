package com.sorald;
import javax.swing.*;
import java.awt.*;

public class MyLooks extends JFrame {

    public MyLooks() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        p = new JPanel(new GridLayout(2, 1));
        p1 = new JPanel();
        p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        myLabel = new JLabel("this is a label");
        myButton = new JButton("press");
        p1.add(myLabel);
        p2.add(myButton);
        p.add(p1);
        p.add(p2);
        setContentPane(p);
        pack();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MyLooks().setVisible(true);
            }
        });
    }

    private JLabel myLabel;
    private JButton myButton;
    private JPanel p, p1, p2;
}

