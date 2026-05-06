package com.sorald;
public class C82225{
    private static int[]  resize(int[] arr) {

        int[] tmp = new int[2*arr.length];
        System.arraycopy(tmp,0,arr,0,arr.length); 
        System.out.println(tmp.length);
        arr = tmp;
        return arr;
    }

}
