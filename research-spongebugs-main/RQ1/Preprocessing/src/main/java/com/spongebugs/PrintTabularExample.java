package com.sorald;
public class PrintTabularExample {
    public static void main( String[] args ) {
        int[] arr1 = { 1, 2, 3 };
        int[] arr2 = { 4, 5, 6 };
        int[] arr3 = { 7, 8, 9 };

        for ( int i = 0 ; i < arr1.length; i++ ) {
            for ( int[] arr : new int[][] { arr1, arr2, arr3 } ) {
                System.out.print( "\t"+ arr[i] );   
            }
            System.out.println();
        }
    }
}

