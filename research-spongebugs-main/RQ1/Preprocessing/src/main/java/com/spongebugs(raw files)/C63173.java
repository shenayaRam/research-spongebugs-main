package com.sorald;
public class C63173{
public void exchange(int[] a) {
    if (a.length < 2) return;
    int tmp = a[0];
    a[0] = a[1];
    a[1] = tmp;
}

}
