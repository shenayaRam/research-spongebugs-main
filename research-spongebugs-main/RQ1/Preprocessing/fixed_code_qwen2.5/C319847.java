package com.sorald;

public class C319847{

    private C319847() {
        // Constructor implementation goes here
    }

    public static int[] MoveToRightOne(int userArray[]) { 
        int newArray [] = new int[userArray.length];
        for(int i = 0, j = 0;j < userArray.length;i++,j++){
            newArray[j] = userArray[i];
            if(userArray[i] == 0 && j+1 < userArray.length){
                j ++;
                newArray[j] = 0;
            }
        }  
        return(newArray); 
    }

}