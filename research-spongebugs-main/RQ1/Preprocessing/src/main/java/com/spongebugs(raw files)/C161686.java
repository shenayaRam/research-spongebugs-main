package com.sorald;
import java.awt.*;
import javax.swing.*;
import java.awt.image.*;


class DiePaint extends JPanel
{
int width=500; int height=500;  //you can change as requred
BufferedImage buffg=new BufferedImage(width,height , BufferedImage.TYPE_INT_ARGB);
Graphics g;

public BufferedImage dieSwitch(int inInt)   //change return type to BufferedImage
{
    return die1();
}
private BufferedImage die1()     // change return type to BufferedImage
{
    g=buffg.getGraphics();   //get Graphics from buffg..
    //reset drawing
    repaint();

    //draw a die with 1 pip   
    g.setColor(Color.BLACK);   //draw all the component on buffg using its Graphics g
    g.drawRect(0,0,50,50);
    g.drawOval(24,24,2,2);
    g.fillOval(24,24,2,2);

    //return graphic
    return buffg;
}
}

