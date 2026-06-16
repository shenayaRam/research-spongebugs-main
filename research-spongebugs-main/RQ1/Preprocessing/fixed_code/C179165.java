package com.sorald;

public class C179165 {
    // <end issue>
    public static long calculateProduct(char[] myArray) {
        long product = 1;
        for (int i = 0; i < myArray.length; i++) {
            long number = Character.getNumericValue(myArray[i]);
            // <end issue>
            product *= number;
        }
        return product;
    }

}