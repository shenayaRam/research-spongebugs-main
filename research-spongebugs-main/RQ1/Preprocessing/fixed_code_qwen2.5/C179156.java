package com.sorald;

import java.util.Arrays;

public class C179156 {
    private C179156() { } 

    public static void minGap(int[] list) { //pass it an array of random integers
       // initialize gap with difference of first two elements of array             
       int gap = Math.abs(list[1] - list[0]);
       // Start the array iteration from second element as we already have difference of first two elements.
       for(int i = 2; i < list.length; i++) { //cycle through the array
          // calculate the difference between two adjacent element. 
          int absDiff = Math.abs(list[i] - list[i-1]); 
          // if the difference is less then the prior minimum it becomes the new minimum.
          if(gap > absDiff) {           
             gap = absDiff;
          }
       }
       System.out.println("The minimum gap between 2 adjacent values is " + gap + " "); 
    }

    public static void main(String[] args) {
        int[] list = {4, 6, 8, 10}; // Example array
        minGap(list);
    }
}


### Explanation of Changes:
- **Private Constructor**: Added a private constructor to the class to prevent direct instantiation.
- **Initialization of Gap**: Initialized the gap with the absolute difference between the first two elements of the array.
- **Loop through Array**: Iterated from index 2 to the end of the array, calculating the difference between each pair of adjacent elements.
- **Comparison and Update**: Checked if the current gap is greater than the previously recorded minimum. If so, updated the gap.

This code now has no issues and compiles correctly with the provided input.