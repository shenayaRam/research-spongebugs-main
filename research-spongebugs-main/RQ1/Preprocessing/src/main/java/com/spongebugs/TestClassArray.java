package com.sorald;
public class TestClassArray {
public static void main(String[] args) {
    int[] array=new int[]{};
    array=shiftLeft(array);
    for(int i=0;i<array.length;i++){
    System.out.print(array[i]+",");
    }
}

public static int[] shiftLeft(int[] someArray){
    if(someArray.length==0){ //check to see if array is empty
        System.out.println("You passed an empty array!");
        return someArray;
    }
    int temp=someArray[0];  //we put the first element to temporary variable
    for(int i=0;i<someArray.length-1;i++){
        someArray[i]=someArray[i+1];
    }
    someArray[someArray.length-1]=temp;/*we put the first element on the last spot in the array*/
    return someArray;

}

}

