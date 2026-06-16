package com.sorald;
public class C86140{
    private C86140() {
        // intentionally hide the implicit public constructor
    }

    public static int getMaxElement(int[] elements) {
        int max = elements[0];
        for (int j = 0; j < elements.length-1; j++) {
            if (elements[j] > max) {
                max = elements[j];
            }
        }
        return max;
    }

}