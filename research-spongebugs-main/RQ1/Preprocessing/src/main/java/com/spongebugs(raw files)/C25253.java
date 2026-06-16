package com.sorald;
public class C25253{
public int[] searchArray(int[] myArr, int num) {
    // get number of elements
    int n = 0;
    for(int i = 0; i < myArr.length; i++) {
        if(myArr[i] == num) {
            n++;
        }
    }

    // create an array
    int[] indices = new int[n];

    // populate the array with indices
    n = 0;
    for(int i = 0; i < myArr.length; i++) {
        if(myArr[i] == num) {
            indices[n++] = i;
        }
    }
    return indices;
}

}
