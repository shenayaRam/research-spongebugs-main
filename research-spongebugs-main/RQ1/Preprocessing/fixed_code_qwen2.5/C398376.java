package com.sorald;

public class C398376 {

    //the method that will be called to sort the array recursively
    public static void selectionSort(double[] arr) {
        selectionSort(arr, 0);
    }

    //this is a recursive helper method.
    //arr is the array to be sorted and index is the current index in
    //the array which will be swapped with the smallest value in the
    //remaining part of the array
    private static void selectionSort(double[] arr, int index) {
        if (index < arr.length - 1) {
            //let index, at first, be the index at which the smallest element is located
            int smallestIndex = index;
            //find the smallest entry in the array from i=index to i=index.length - 1
            for (int i = index + 1; i < arr.length; i++) {
                //if the element at i is smaller than the element at smallestIndex, then update the value of smallestIndex
                if (arr[i] < arr[smallestIndex]) {
                    smallestIndex = i;
                }
            }
            //swap the elements of arr[smallestIndex] and arr[index]
            double t = arr[index];
            arr[index] = arr[smallestIndex];
            arr[smallestIndex] = t;
            selectionSort(arr, index + 1);
        }
    }
}