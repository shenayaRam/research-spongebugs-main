package com.sorald;
public class C179165{
public static long calculateProduct(char[] myArray) {
    long product = 1;
    for (int i = 0; i < myArray.length; i++) {
        long number = myArray[i] - '0';
        product *= number;
    }
    return product;
}

}
