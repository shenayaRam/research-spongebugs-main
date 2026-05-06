package com.sorald;
 /**
 *
 *Author : Mark Dave Soriano 
 *Studied @ STI General Santos City , Philippines
 *Copro - Exercise 
 * "Snow Man"
 *Objective: Wave the hands of the snowman
 *
 *
 */

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class SnowMan extends Applet implements  ActionListener
{
            Button button2Wave = new Button ("Wave");   
            int xStart = 198;
            int yEnd = 169;
            int xEndingsStart = 150;
            int yStartEndings = 125;
            int ctr;
            int ctr2nd;

      public void init ()
      { 
            setLayout(new BorderLayout());
            add(button2Wave, BorderLayout.SOUTH);
            button2Wave.addActionListener(this);
      }
      public void paint(Graphics g)
    {   
       g.setColor(Color.blue);
       g.fillRect(0, 250, 500,150 ); // ground

       g.setColor (Color.yellow);
       g.fillOval (-40, -40, 80, 80); // sun

       g.setColor(Color.white);     
       g.fillRoundRect(219,74,75,75,75,75);//head
       g.fillRoundRect(175,148,150,150,150,150); //body
       g.fillRoundRect(63,10,130,60,80,80);//dialog oval

       g.setColor(Color.black);
       g.fillRoundRect(248,180,10,10,10,10);//body buttons
       g.fillRoundRect(248,210,10,10,10,10);//body buttons
       g.fillRoundRect(248,240,10,10,10,10);//body buttons
       g.fillRoundRect(248,270,10,10,10,10);//body buttons
       g.drawString("Hi! I'm Olaf ", 97,35);//body buttons
       g.drawString("and I like Warm Hugs ", 70,45);

       g.fillRoundRect(240,100,10,10,10,10);//eyes
       g.fillRoundRect(264,100,10,10,10,10);//eyes
       g.drawArc(232,65,50,70,245,50);//smile

       g.drawLine (230, 75, 280, 75); // brim of hat
       g.fillRect(235,50, 40, 25); // top of hat

       g.drawLine(xStart,yEnd, xEndingsStart, yStartEndings);//right arm
       g.drawLine(300,169, 350, 125);//left arm
       setBackground( Color.cyan);

       if (ctr==1)
       {
            g.clearRect(98,70,100,100);
            ctr +=1;
            g.clearRect(300,70,100,100);
            if (ctr==2)
            {
                g.drawLine(xStart,yEnd, 131, 169);
                g.drawLine(300,169,369,169);
                ctr2nd+=1;
                if(ctr2nd==4)
                {
                    ctr2nd-=3;
                }
            }
        }
        //wave down
       if(ctr2nd==2)
       {
            g.clearRect(98,70,100,100);
            ctr2nd +=1;
            g.clearRect(300,70,100,100);

            if(ctr2nd==3)
            {
                g.drawLine(xStart,yEnd, xEndingsStart, yStartEndings);
                g.drawLine(300,169, 350, 125);
                ctr-=2;
            }
       }
         //wave up

    }

    public void actionPerformed (ActionEvent e)
    {   
        Object source = e.getSource();
        if (source==button2Wave)
        {   
         System.out.println ("Counter Value: " + ctr);
         if (ctr==0)
         {
         this.repaint(98,70,100,100);
         this.repaint(300,70,100,100);
         ctr +=1;
         }
         if(ctr2nd==1)
         {
         this.repaint(98,70,100,100);
         this.repaint(300,70,100,100);
         ctr2nd+=1;
         }  
        }

    }
}

