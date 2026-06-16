package com.sorald;

public class C198788 {
    public void findHighest(int[] array) {  
        int highest = array[0];
        
        int secondHighest = array[0]; 
        
        for (int i = 0; i < array.length; i++) {
            if (array[i] > highest) {  
                secondHighest = highest;
                highest = array[i];
            }  
        } // end for  
    } // end method  

}