package com.sorald;
public class C65890{
public static int[][] reverseColumns(int[][] matrix){
    int rows=matrix.length;
    int[] temp=null;
    for (int row=rows-1; row>=rows/2; row--){
        temp = matrix[row]; 
        matrix[row]=matrix[rows-1-row];
        matrix[rows-1-row] = temp;
    }
    return matrix;
}

}
