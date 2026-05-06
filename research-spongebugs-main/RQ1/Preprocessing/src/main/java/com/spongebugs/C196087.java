package com.sorald;
public class C196087{
public static int[] makeCumul(int[] in) {
    int[] out = new int[in.length];
    int sum = 0;
    for(int i = 0; i < in.length; i++){
        sum += in[i];
        out[i] = sum;
    }
    return out;
}

}
