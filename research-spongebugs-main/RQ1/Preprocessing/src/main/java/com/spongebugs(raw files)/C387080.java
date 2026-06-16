package com.sorald;
public class C387080{
public static int maxLength(int[] array) {
    if (array.length <= 1) return array.length; // check for null also
    int maxLength = 1;
    int curLength = 1;
    for (int i = 1; i < array.length; i++) {
        //extra check to finish earlier if possible (you may omit it)
        if ((array.length - i + curLength) <= maxLength)
            return maxLength;
        if (array[i] > array[i-1]) //use >= if equal elements count too
            curLength++;
        else {
            if (maxLength < curLength)
                maxLength = curLength;
            curLength = 1;
        }

    }
    //final check (in case the last element is included in maxLength)
    if (maxLength < curLength)
        return curLength;
    return maxLength;
}

}
