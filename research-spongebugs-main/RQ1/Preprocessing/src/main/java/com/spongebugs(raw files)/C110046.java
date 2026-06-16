package com.sorald;
public class C110046{
public static boolean CheckCol(int a, int b, int[][] sudoku, int rnum)
    {
        boolean check1 = true;
        for(int c = a; c > 0; c--)
        {
            if(sudoku[c - 1][b] == rnum)
            {
                return false;
            }
        }

        return check1;
    }

}
