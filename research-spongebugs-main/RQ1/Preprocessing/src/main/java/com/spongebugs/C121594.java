package com.sorald;
public class C121594{
public static int findAverage(int[] array) {
    int total = 0;
    for (int i = 0; i <= array.length; i++) {
        total = total + array[i];
    }
    return total / array.length;
}

}
