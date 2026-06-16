package com.sorald;

import java.awt.*;
import javax.swing.*;
import java.awt.image.*;

class DiePaint extends JPanel
{
    int width = 500; // You can change as required
    BufferedImage buffg;
    
    public BufferedImage dieSwitch(int inInt)
    {
        return die1();
    }
    
    private BufferedImage die1()     // change return type to BufferedImage
    {
        g = buffg.getGraphics();   // get Graphics from buffg..
        //reset drawing
        repaint();

        //draw a die with 1 pip   
        g.setColor(Color.BLACK);   //draw all the component on buffg using its Graphics g
        g.drawRect(0,0,50,50);
        g.drawOval(24,24,2,2);
        g.fillOval(24,24,2,2);

        return buffg;
    }
}