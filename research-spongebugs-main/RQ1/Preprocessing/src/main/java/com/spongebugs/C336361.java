package com.sorald;
        import javax.swing.*;
        import java.awt.*;
        import java.awt.event.*;
        class frame extends JFrame 
       { 
       JButton b;
       public frame()
        {
           setLayout(new BorderLayout());
           b=new JButton("Press");
           add(b,BorderLayout.SOUTH);
           b.addActionListener(new ActionListener(){
           public void actionPerformed(ActionEvent e)
            {
             b.setText("Clicked");
            }
          });
        }

        public static void main (String[] args) {
            frame f=new frame();
            f.setExtendedState(MAXIMIZED_BOTH);
            f.setVisible(true);
        }
      }

