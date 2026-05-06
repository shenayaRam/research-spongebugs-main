package com.sorald;


class ArrayExample {

    public int[] removeEntry(int skipIndex, int[] sourceArray){
        int[] newArray = new int[sourceArray.length - 1];
        int targetIndex = 0;
        for(int i = 0; i < sourceArray.length; i++){
            if(i != skipIndex){
                newArray[targetIndex++] = sourceArray[i];
            }
        }
        return newArray;
    }
}

