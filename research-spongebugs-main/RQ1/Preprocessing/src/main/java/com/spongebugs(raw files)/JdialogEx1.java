package com.sorald;


import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridLayout;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class JdialogEx1 {
    public static void main(String[] args) {
        createKunde();
    }

    public static void createKunde(){
        Frame frame = new JFrame();
        JDialog addDialog = new JDialog(frame);
        JPanel addContentPane =(JPanel) addDialog.getContentPane();
        addContentPane.setBorder(new EmptyBorder(12,12,12,12));

        addContentPane.setLayout(new BorderLayout(6,6));

        addDialog.setTitle("Opret Kunde");
        addDialog.setSize(800, 400);
        addDialog.setLocationRelativeTo(frame);
        addDialog.setModal(true);


        JPanel addContent = new JPanel();
        addContent.setLayout(new GridLayout(4,4));

        JTextField addName = new JTextField(50);
        addContent.add(addName);

        JTextField addAge = new JTextField(50);
        addContent.add(addAge);

        JTextField addPhone = new JTextField(50);
        addContent.add(addPhone);

       addContentPane.add(addContent, BorderLayout.WEST);
       addDialog.setVisible(true);
    }

}

