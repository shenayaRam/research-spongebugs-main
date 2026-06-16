package com.sorald;
public class C377644{
public static void main(String[] args) {
    int value = 5;
    int[] output=Arr(value);
    for(int i=0; i<value; i++){
        System.out.println((i+1)+ "=" + output[i]);
    }
}

private static int[] Arr(int n){
    int[] x = new int[n];
    for(int i = 0; i<n; i++){
        x[i] = i+1;
    }
    return x;
}

}
