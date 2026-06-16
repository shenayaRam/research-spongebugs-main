package com.sorald;

public class C345596 {

    // Corrected the code by adding a private constructor
    private C345596() {}

    public static int equal(int[] a, int[] b) {
        int count = 0;
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; i < b.length - 1; j++) {

                if (a[j] < b[j]) {
                    // we came to the part where all elements in b are bigger 
                    // than our selected element in a
                    break;
                }
                else if (a[j] == b[j]) {
                    count++;
                }
            }
        }
        System.out.println(count);
        return count;
    }

}