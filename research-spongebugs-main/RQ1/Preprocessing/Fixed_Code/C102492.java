package com.sorald;

public class C102492 {

    private C102492() {
        // Prevent instantiation
    }

    /**
     * Internal method that merges two sorted halves of a subarray
     * @param a an array of Comparable items
     * @param tempo an array to place the merged result
     * @param leftpos the left-most index of the subarray
     * @param rightpos the index of the start of the second half
     * @param rightend the right-most index of the subarray
     **/
    private static void merge(Integer[] a, Integer[] tempo, int leftpos, int rightpos, int rightend) {
        int leftend = rightpos - 1;
        int tempos = leftpos;
        int nbelement = rightend - leftpos + 1;

        while (leftpos <= leftend && rightpos <= rightend) {
            if (a[leftpos].compareTo(a[rightpos]) <= 0) {
                tempo[tempos++] = a[leftpos++];
            } else {
                tempo[tempos++] = a[rightpos++];
            }
        }

        while (leftpos <= leftend) {
            tempo[tempos++] = a[leftpos++];
        }

        while (rightpos <= rightend) {
            tempo[tempos++] = a[rightpos++];
        }

        for (int i = 0; i < nbelement; i++, rightend--) {
            a[rightend] = tempo[rightend];
        }
    }
}