package com.sorald;
public class C342494{
    private C342494() { }
    
    public static int sumSquareDigits(int n) {
        if (n < 10) return (int) Math.pow(n, 2);
        
        // Recursively compute the sum of squares for larger numbers
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        
        return sum;
    }
}