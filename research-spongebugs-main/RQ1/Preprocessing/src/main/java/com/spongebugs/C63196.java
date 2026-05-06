package com.sorald;
public class C63196{
public int[] exchange(int[] a){
    int c[] = new int[a.length];
    c[0] = a[1];
    c[1] = a[0];
    for(int i = 2; i < a.length; i++)
        c[i] = a[i];
    return c;
}

}
