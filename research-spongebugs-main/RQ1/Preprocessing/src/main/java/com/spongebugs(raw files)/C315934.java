package com.sorald;
public class C315934{
public void print2DArray() {
    int [][] gameboard = new int[6][5];
    for(int i = 0; i < gameboard.length; i++)
    {
        printDashLine(gameboard[0].length);
        for(int j = 0; j < gameboard[i].length; j++)
        {
            System.out.printf("|%4d", gameboard[i][j]);

        }
        System.out.println('|');
    }
    printDashLine(gameboard[0].length);
}

private void printDashLine(int length) {
    for(int i = 0; i < length*4+(length+1); i++) {
        System.out.print('-');
    }
    System.out.println();
}

}
