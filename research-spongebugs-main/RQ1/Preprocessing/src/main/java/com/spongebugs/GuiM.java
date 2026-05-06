package com.sorald;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class GuiM extends JFrame{
    private JPanel map;
    private JPanel buttons;
    private JLabel imageLabel;
    public GuiM(){
        JScrollPane scroller = new JScrollPane(map);  
        this.getContentPane().add(scroller, BorderLayout.EAST); 
        map = new JPanel();
        map.setLayout(new GridLayout());
        buttons = new JPanel();
        imageLabel =  new JLabel(new ImageIcon(getClass().getResource("MapLI.png")));
        JScrollPane scrollpane=new JScrollPane(imageLabel);
        map.add(scrollpane);
        setLayout(new GridLayout());
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        setResizable(true);
        add(map);
        add(buttons);
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}

