package com.sorald;
public class C149216{
public static void initializeTable(int[][] blastTable, int startValue) {
    for (int i = 0; i < blastTable.length; i++) {
        for (int j = 0; j < blastTable[i].length; j++) {
            blastTable[i][j] = startValue--;
            System.out.println( blastTable[i][j]);
        }
    }
}

}
