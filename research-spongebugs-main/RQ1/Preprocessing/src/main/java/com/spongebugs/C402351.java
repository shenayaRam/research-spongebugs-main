package com.sorald;
public class C402351{
public int product(int array[], int post, int index) {

    int prev = 1;

    if (index < array.length) {

        prev = product(array, post * array[index], index + 1);
        int current = array[index];
        array[index] = post * prev;
        prev *= current;
    }

    return prev;
}

}
