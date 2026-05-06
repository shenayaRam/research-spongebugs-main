package com.sorald;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 *
 * @author Olubori
 */
public class MusicBar extends JFrame{

    /**
     * @param args the command line arguments
     */
    JPanel [] lab;
    Timer tim;
    public MusicBar()
    {
        JPanel pan = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        lab = new JPanel[20];

        for(int i = 0; i<lab.length; i++)
        {
            lab[i] = new JPanel();
            lab[i].setBackground(Color.red);
            pan.add(lab[i]);
        }



        tim = new Timer(2000, new ActionListener() {


            int i = 0;
            @Override
            public void actionPerformed(ActionEvent e) {
               lab[i].setBackground(Color.blue);
               i++;
               if(i==lab.length)
                   tim.stop();
            }
        });

        tim.start();

        this.add(pan);


    }



    public static void main(String[] args) {
        // TODO code application logic here
        MusicBar mb = new MusicBar();

        mb.setSize(500, 500);
        mb.setVisible(true);
         mb.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }


}

