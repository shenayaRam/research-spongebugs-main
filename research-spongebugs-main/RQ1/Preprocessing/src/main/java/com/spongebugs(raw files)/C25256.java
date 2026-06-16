package com.sorald;
public class C25256{
public int[] searchArray(int[] myArr, int num){
    int counter = 0;     
    //Finding the new Array lenght here;  
    for(int i=0; i < myArr.length; i++){
        if(myArr[i] == num){
            counter++;          
        }               
    }    
   //Creating new array here
   int[] newArr = new int[counter];
    //  Storing the index in the Second array.
    for(int i=0,j=0; i < myArr.length; i++){
         if(myArr[i] == num){
              newArr[j++] = i;                  
         }
    }        
    return newArr;
}

}
