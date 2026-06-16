package com.sorald;
public class C345757 {
    private int[] arr;  // Private variable to store array data

    // Constructor to initialize the array
    public C345757(int[] arr) {
        this.arr = arr;
    }

    // Method to calculate the product of odds in a given array
    public static int productOfOdds(int[] arr, int index) {
        if (index == 1) 
        { 
            if ((arr[index-1]%2) != 0)  
             return arr[index-1]; 
            else 
             return 1; 

        }

        // Recursively calculate the product of odds
        else if((arr[index-1]%2) != 0 )           
         return (arr[index-1] * productOfOdds(arr, index-1));            
    }        
}