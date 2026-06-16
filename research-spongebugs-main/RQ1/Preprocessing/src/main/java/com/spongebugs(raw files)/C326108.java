package com.sorald;
public class C326108{
// assuming ascending order   
boolean isWithinRange (int [] sortedArray, int min, int max)
{
    int minArr, maxArr;

    minArr = sortedArray [0];

    maxArr = sortedArray [sortedArray.length-1];

    // xxxx..[oooo].. OR  ..[oooo]..xxxx
    if (minArr > max || maxArr < min) return false;

    // ..xx[xxxx]xx..
    if (minArr >= min && maxArr <= max) return true;

    // ..xx[xxooo]..
    if (minArr >= min && minArr <= max) return true;

    // ..[oooxx]xx..
    if (maxArr >= min && maxArr <= max) return true;

    return false;
}

}
