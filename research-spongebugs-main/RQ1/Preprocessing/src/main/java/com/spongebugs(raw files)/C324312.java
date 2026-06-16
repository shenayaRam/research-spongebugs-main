package com.sorald;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class TestText{
public static void main(String[] args)

{

JFrame frame=new JFrame("TextFieldTest");
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
JPanel mainPanel=new JPanel();


     JTextField txtTemp;
    txtTemp = new JTextField();
    txtTemp.setBounds(350, 57, 86, 20);
    mainPanel.add(txtTemp);
    txtTemp.setColumns(10);


JButton  btnTest = new JButton("TEST");

    btnTest.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            String filePath = txtTemp.getText();
            System.out.println("File path is" +filePath);
        }
    });

frame.add(BorderLayout.SOUTH,btnTest);
frame.add(mainPanel);
frame.setSize(600,600);
frame.pack();
frame.setVisible(true);

}//main ends


}//class ends

