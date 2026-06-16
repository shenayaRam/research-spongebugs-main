package com.sorald;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class SwingControlDemo {
    String[] m;
    int i = 0;
    String append = "";
    private JFrame mainFrame;
    private JLabel headerLabel;
    private JLabel statusLabel;
    private JPanel controlPanel;

    public SwingControlDemo() {
        prepareGUI();
    }

    public static void main(String[] args) {
        SwingControlDemo swingControlDemo = new SwingControlDemo();      
        swingControlDemo.showTextAreaDemo();
    }

    private void prepareGUI(){
        mainFrame = new JFrame("Java Swing Examples");
        mainFrame.setSize(400, 400);
        mainFrame.setLayout(new GridLayout(3, 1));
        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent){
                System.exit(0);
            }
        });    
        headerLabel = new JLabel("", JLabel.CENTER);        
        statusLabel = new JLabel("",JLabel.CENTER);    

        statusLabel.setSize(350, 100);

        controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        mainFrame.add(headerLabel);
        mainFrame.add(controlPanel);
        mainFrame.add(statusLabel);
        mainFrame.setVisible(true);  
    }

    private void showTextAreaDemo(){
        headerLabel.setText("Control in action: JTextArea"); 

        JLabel  commentlabel= new JLabel("Comments: ", JLabel.RIGHT);

        final JTextArea commentTextArea = 
           new JTextArea("This is a Swing tutorial "
              +"\n to make GUI application in Java."+"\n to make GUI application in Java"+"\n to make GUI application in Java",5,20);

        JScrollPane scrollPane = new JScrollPane(commentTextArea);    

        JButton showButton = new JButton("Show");

        showButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {     
             String s=commentTextArea.getText(); 
                 m=s.split("\n");
                t.start();

             }
        }); 

        t=new Timer(1000,new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
            i++;
            append="";
            if(i<=m.length)
            {
             for(int j=i;j<m.length;j++)
             {
              append=append+m[j];
// <end issue>
             }  
             commentTextArea.setText(append);

            }

            else
            {
            t.stop();   
            }
      }});
  controlPanel.add(commentlabel);
  controlPanel.add(scrollPane);        
  controlPanel.add(showButton);
  mainFrame.setVisible(true);  
     }
}