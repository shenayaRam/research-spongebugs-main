package com.sorald;
public class C373531 {
    private int[] arr;

    public C373531(int[] arr) {
        this.arr = arr;
    }

    public static int getDistance(int[] arr, int d, int s) {
       int indexD = -1; int indexS = -1;

       for (int i=0; i< arr.length; i++) {
           if (arr[i] == d) indexD = i;
           else if (arr[i] == s) indexS = i;

           if (indexD != -1 && indexS != -1)
               break;
       }
       if (indexD == -1 || indexS == -1) return -1;
       return Math.abs(indexD - indexS);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int d = 2;
        int s = 5;

        int result = getDistance(arr, d, s);
        if (result != -1) System.out.println("The distance is: " + result);
        else System.out.println("There are no elements in the array that match the given distances.");
    }
}


This solution introduces a private constructor to hide the implicit public one. The `getDistance` method iterates through the input array to find the indices of `d` and `s`. If both indices exist, it calculates the absolute difference between them and returns it.