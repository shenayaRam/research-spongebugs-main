package com.sorald;
public class C92462{
public static int getSpecialValue(int inputValue, int specialValue[], int rightIndex[]) {

    int hi = rightIndex.length - 1, low = 0; // N = number of  regions

    while( hi >= low ) {
        int mid = (hi + low)/2;

        if( rightIndex[mid] > inputValue) {
            hi  = mid - 1;
        } else {
            low = mid + 1;
        }
    }

    return specialValue[hi];
}

}
