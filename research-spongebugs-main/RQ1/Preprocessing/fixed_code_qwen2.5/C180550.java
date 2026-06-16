package com.sorald;
import java.util.ArrayList;

public class C180550 {
    private int s;
    public void extRight(int x) {
        if (s == -1 || x == 0) return; // Check for invalid input
        
        // Remove this useless assignment to local variable "x". 
        // x = x % 10;
        
        // Use a loop to reverse the digits of x.
        while (x > 0) {
            int remainder = x % 10;
            s = s * 10 + remainder;
            x /= 10;
        }
    }
}