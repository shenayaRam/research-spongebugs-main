package com.sorald;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
public class ServerGridGenerator extends JFrame {
public int serverPlayerXPos = 0;
public int serverPlayerYPos = 0;
int row = 10;
int column = 10;
int sizeGrid = 700;
JButton[][] squareButtons = new JButton [row][column];

public  void frameGen(){

ServerGridGenerator frame = new ServerGridGenerator(row, column);
frame.setPreferredSize(new Dimension(sizeGrid, sizeGrid));
frame.setLocationRelativeTo(null);
frame.pack();
frame.setVisible(true);
}

public ServerGridGenerator(int r, int c) {
squareButtons = new JButton [r][c];
Container pane = getContentPane();
pane.setLayout(new GridLayout(r, c));
for(int y=0; y<c; y++){
    for (int x=0; x<r; x++) {
         squareButtons[y][x] = new JButton("");
         squareButtons[y][x].setOpaque(true);
         squareButtons[y][x].setBackground(Color.white);
         squareButtons[y][x].setEnabled(false);
         pane.add(squareButtons[y][x]);
     }        
}
}


 public void serverPlayerMoveRight (int moveBy){
 for (int i=0; i<moveBy; i++) {
     serverPlayerXPos = serverPlayerXPos + 1;
     squareButtons[serverPlayerYPos][serverPlayerXPos].setText(" P1");
  }
 }

 public void serverPlayerMoveLeft (int moveBy){
 for (int i=0; i<moveBy; i++) {
    serverPlayerXPos = serverPlayerXPos - 1;
    squareButtons[serverPlayerYPos][serverPlayerXPos].setText(" P1");
 }
 }
 public void serverPlayerMoveForward (int moveBy){
 for (int i=0; i<moveBy; i++) {
     serverPlayerYPos = serverPlayerYPos + 1;
     squareButtons[serverPlayerYPos][serverPlayerXPos].setText(" P1");
  }
  }
 public void serverPlayerMoveBackward (int moveBy){
 for (int i=0; i<moveBy; i++) {
     serverPlayerYPos = serverPlayerYPos - 1;
     squareButtons[serverPlayerYPos][serverPlayerXPos].setText(" P1");
  }
  }
  }

