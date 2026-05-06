package com.sorald;
public class C271798{
 // getting the maximum value
    public static int getMaxValue(int[] array){  
          int maxValue = array[0];  
          for(int i=1;i < array.length;i++){  
            if(array[i] > maxValue){  
              maxValue = array[i];  
            }  
         }  
         return maxValue;  
    } 

}
