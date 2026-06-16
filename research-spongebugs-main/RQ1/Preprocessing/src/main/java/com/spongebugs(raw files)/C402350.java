package com.sorald;
public class C402350{
public int[] otherIndexProduct(int array[]) {

    int results[] = new int[array.length];

    results[0] = 1;

    for (int i = 0; i < array.length - 1; i++) {

        results[i + 1] = results[i] * array[i];
    }

    int before = 1;

    for (int i = array.length - 1; i >= 0; i--) {

        results[i] *= before;
        before *= array[i];
    }

    return results;
}

}
