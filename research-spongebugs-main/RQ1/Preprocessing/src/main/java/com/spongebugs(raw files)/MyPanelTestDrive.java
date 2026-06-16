package com.sorald;
import javax.swing.*;

public class MyPanelTestDrive{
        public static void main(String [] args){
             JFrame myFrame = new JFrame("Panel Test Drive");
             myFrame.setSize(800,600);
             JPanel myPanel = new JPanel();
             myPanel.setBorder(BorderFactory.createTitledBorder("Panel Title"));
             myFrame.add(myPanel);
             myFrame.setVisible(true);
        }
}

