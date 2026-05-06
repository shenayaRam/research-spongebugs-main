package com.sorald;
public class C307225{
public int uniques(int[] a) {
    int unique = 1;
    boolean seen = false;

    for (int i = 1; i < a.length; i++) {
        for (int j = 0; j < i; j++) {
            if (a[i] == a[j]) {
                seen = true;
            }
        }
        if (!seen) {
            unique++;
        }
        seen = false;
    }
    return unique;
}

}
