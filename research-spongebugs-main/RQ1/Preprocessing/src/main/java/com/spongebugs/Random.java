package com.sorald;


import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

public class Random
{
    public static void main(String[] args)
    {
        JButton b1 = new JButton("Press to read a file");
        JButton b2 = new JButton("Save");
        JPanel middlePanel = new JPanel();
        final StringBuilder filename = new StringBuilder("");
        middlePanel.setBorder(new TitledBorder(new EtchedBorder(), "Text Reading Box"));

        // create the middle panel components

        final JTextArea display = new JTextArea(16, 58);
        display.setEditable(true);
        JScrollPane scroll = new JScrollPane(display);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        // Add Text area in to middle panel
        middlePanel.add(scroll);

        // My code
        JFrame frame = new JFrame("Text Reader 0.4 Beta");
        frame.add(middlePanel);
        frame.add(b1, BorderLayout.NORTH);
        frame.add(b2, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLayout(new BorderLayout());
        b1.addActionListener(new ActionListener()
        {

            public void actionPerformed(ActionEvent e)
            {
                JFileChooser chooser = new JFileChooser();
                chooser.showOpenDialog(null);
                File f = chooser.getSelectedFile();
                filename.append(f.getAbsolutePath());

                try
                {

                    FileReader reader = new FileReader(filename.toString());
                    BufferedReader br = new BufferedReader(reader);
                    display.read(br, null);
                    br.close();
                    display.requestFocus();

                }

                catch (Exception error)
                {
                    System.err.println("Could'nt read a file");
                }
            }

        });
        b2.addActionListener(new ActionListener()
        {

            @Override
            public void actionPerformed(ActionEvent e)
            {
                String textToSet = display.getText();
                try
                {
                    PrintWriter writer = new PrintWriter(filename.toString(), "UTF-8");
                    writer.write(textToSet);
                    writer.close();
                }
                catch (FileNotFoundException | UnsupportedEncodingException exc)
                {
                    System.err.println("Could'nt write to the file");
                }

            }
        });
    }
}

