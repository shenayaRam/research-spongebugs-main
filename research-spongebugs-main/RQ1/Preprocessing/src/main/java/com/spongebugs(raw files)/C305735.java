package com.sorald;
public class C305735{
public double[] answer(float[] array){
    double[] newArray = new double[array.length];
    for ( int i = 0 ; i < array.length ; i++ ) 
        newArray[i] = (double) array[i];
    return newArray;
}

}
