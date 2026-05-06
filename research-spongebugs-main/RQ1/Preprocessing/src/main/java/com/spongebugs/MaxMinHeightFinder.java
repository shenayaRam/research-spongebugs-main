package com.sorald;
public class MaxMinHeightFinder {

    // logic to sort the elements
    public static void sortIndividualsByHeight(double array[]) {
        int n = array.length;
        int k;
        for (int m = n; m >= 0; m--) {
            for (int i = 0; i < n - 1; i++) {
                k = i + 1;
                if (array[i] > array[k]) {
                    swapNumbers(i, k, array);
                }
            }
        }
        printHeights(array);
    }

    private static void swapNumbers(int i, int j, double[] array) {

        double temp;
        temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    private static void printHeights(double[] input) {

        //System.out.println(""+ Arrays.toString(input));

        System.out.println("Min Height : "+ input[0]);

        System.out.println("Max Height : "+ input[input.length-1]);
    }

    public static void main(String[] args) {
        double[] heights = { 4.0, 2.5, 9.6, 6.4, 23.2, 12.6, 14.4, 7.5, 1.4 };
        sortIndividualsByHeight(heights);
    }

} 

