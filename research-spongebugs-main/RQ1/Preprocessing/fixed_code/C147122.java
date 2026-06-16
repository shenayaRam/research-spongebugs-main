package com.sorald;

public class C147122 {
    public int solution(int[] A, int N) {
        // Initialize variables
        int p = 0;
        int q = N - 1;
        int diff = 0;
        
        // Iterate through entire loop
        for (; bi >= 0; --bi) {
            // Initialization
            p = q = bi;
            
            // Looking from the front
            for (fi = 0; fi < bi; fi++) {
                if (A[fi] <= A[p] && A[q] >= A[fi] && fi < bi) {
                    p = fi;
                    break;
                }
            }
            if (diff < (q - p)) {
                diff = (q - p);
            }

            // If no valid pair is found, return -1
            if (diff >= bi) {
                break;
            }
        }
        return diff;
    }
}