package com.sorald;
public class C192824{
int sum2D(int a[][], int row, int col) {

    if (row == a.length-1)
        return a[row][col];

    if(col == a[row].length-1)
        return a[row][col]+sum2D(a,row+1,0);

    return a[row][col]+sum2D(a,row,col+1);
}

}
