package com.sorald;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GridButtonClass extends JButton implements ActionListener{

int xValue;
int yValue;

ImageIcon waterImage = new ImageIcon( "Water.png" );
ImageIcon redImage = new ImageIcon( "Red.png" );
ImageIcon battleship1 = new ImageIcon( "BattleShip1.png" );
ImageIcon battleship2 = new ImageIcon( "BattleShip2.png" );
ImageIcon battleship3 = new ImageIcon( "BattleShip3.png" );
ImageIcon battleship4 = new ImageIcon( "BattleShip4.png" );

public GridButtonClass(int x, int y){
    xValue = x;
    yValue = y;
    setIcon( waterImage );
    this.addActionListener(this);
}

public void actionPerformed(ActionEvent e){
    System.out.println( "X Value = " + xValue + " Y Value = " + yValue );
    setIcon( redImage );
}

}

