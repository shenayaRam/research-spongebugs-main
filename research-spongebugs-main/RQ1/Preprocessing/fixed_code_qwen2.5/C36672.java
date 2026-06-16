package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C36672 {
    
    /**
     * Calculate the sum of elements in an array A up to index n-1.
     * @param A The array of integers.
     * @param n The last index of the array.
     * @return The sum of the elements up to index n-1.
     */
    static int sumN(int[] A, int n) {
        
        if (n < 0 || n > A.length - 1) return 0; // or some error value
        if (n == 0) return A[0]; // so not n
        
        // Calculate the sum recursively from index n-1 to 0
        return sumN(A, n - 1) + A[n];
    }
}