package com.sorald;
     import java.awt.GridLayout;
     import javax.swing.JButton;
     import javax.swing.JFrame;
     import javax.swing.JPanel;

      public class MyFrameClass extends JFrame 
      {

    public MyFrameClass(){

   JPanel main = new JPanel(new GridLayout(1, 1));
   JButton button = new JButton();
   add(main.add(new JPanel().add(button)));
   setSize(800,600);
   setVisible(true);


  }
 public static void main (String [] args)
 {
   new MyFrameClass();
 }

 }

