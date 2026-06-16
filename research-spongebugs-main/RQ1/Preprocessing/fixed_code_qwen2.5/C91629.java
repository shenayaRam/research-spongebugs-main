package com.sorald;

private C91629() {
    this(0, 1); // Set default value for length and index
}

public class C91629 {
    public static boolean isSorted(double[] list) {
        int length = list.length;
        int i = 1;
        while (i < length && sorted) { 
            sorted = (list[i-1] > list[i]);
            i++;
        }
        return sorted;  
    }

    private C91629(int length, int index) {
        this.length = length;
        this.index = index;
    }

}