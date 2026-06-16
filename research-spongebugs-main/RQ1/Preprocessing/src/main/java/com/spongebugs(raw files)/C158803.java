package com.sorald;
public class C158803{
public static int[] find(int a[][], int val) {
    for(int i = 0 ; i < a.length ; ++i) {
        for(int j = 0 ; j < a[i].length ; ++j) {
            if(a[i][j] == val) {
                return new int[] {i, j};
            }
        }
    }
    return null;
} 

}
