package com.sorald;
public class C150380{
public static void main(String[] args) {
    // TODO Auto-generated method stub

    int [] [] blastTable = new int [8] [8];

    int counter = 32;

    for(int i = 0; i < blastTable.length; i++) {

        for(int j = 0; j < blastTable[i].length; j++) {
            blastTable[i][j] = counter;
            counter--;
            System.out.print(blastTable[i][j]+" ");
        }
        System.out.print("\n");
    }

}

}
