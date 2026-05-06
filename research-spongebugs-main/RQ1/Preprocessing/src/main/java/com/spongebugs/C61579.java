package com.sorald;
 import java.util.Scanner;
 import javax.swing.*;
 import java.awt.*;

 class PROB4_CHAL1 extends JFrame 
 {
    JButton b[]=new JButton[10];
        public PROB4_CHAL1()
        {
            setLayout(null);
            setVisible(true);
            setSize(100,100);
          for(int i=0;i<10;i++)
           {
           b[i]=new JButton(""+i);// or b[i]=new JButton(new ImageIcon("path"));
           b[i].setBounds(i*10,i*20,50,20);
           add(b[i]);
           }

        }

       public static void main(String[] args)
        {
         new PROB4_CHAL1();
          }
   }

