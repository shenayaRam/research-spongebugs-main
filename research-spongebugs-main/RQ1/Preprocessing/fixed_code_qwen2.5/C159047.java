package com.sorald;

public class C159047 {
    // Private constructor to hide the implicit public one.
    private C159047() {}

    public static int getBinomial(int n, double p) {
        // Calculate log(q)
        double log_q = Math.log(1.0 - p);
        
        // Initialize sum and index
        double sum = 0;
        int x = 0;
        
        // Generate random numbers until sum is less than log(q)
        while (true) {
            // Add random number to sum
            sum += Math.random() / (n - x);
            
            // Check if sum is less than log(q)
            if (sum < log_q) {
                return x;
            }
            
            // Move the index one step forward
            x++;
        }
    }
}