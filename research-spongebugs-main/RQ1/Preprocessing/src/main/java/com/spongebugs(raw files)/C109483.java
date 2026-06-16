package com.sorald;
public class C109483{
private static void insertionSort(int[] intArray) {
    for(int i=1; i<intArray.length; i++){
        int temp = intArray[i];
        int j;
        for(j=i-1; j>=0 && temp<intArray[j]; j--){
            intArray[j+1]=intArray[j];
        }
        intArray[j+1] = temp;
    }
}

}
