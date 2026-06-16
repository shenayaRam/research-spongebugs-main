package com.sorald;
import java.awt.*;
import javax.swing.*;
public class Pan extends JFrame {
public Pan(){
    JPanel panel = new JPanel(new GridLayout(4,3));

    JButton zero = new JButton(""+0);
    JButton one = new JButton(""+1);
    JButton two = new JButton(""+2);
    JButton three = new JButton(""+3);
    JButton four = new JButton(""+4);
    JButton five = new JButton(""+5);
    JButton six = new JButton(""+6);
    JButton seven = new JButton(""+7);
    JButton eight = new JButton(""+8);
    JButton nine = new JButton(""+9);

    panel.add(zero);
    panel.add(one);
    panel.add(two);
    panel.add(three);
    panel.add(four);
    panel.add(five);
    panel.add(six);
    panel.add(seven);
    panel.add(eight);
    panel.add(nine);
    add(panel);
}

public static void main(String[] args){
    Pan frame = new Pan();
    frame.setSize(800, 800);
    frame.setLocationRelativeTo(null);
    frame.setTitle("Number Pad");
    frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
    frame.setVisible(true);

}}

