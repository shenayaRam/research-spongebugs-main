package com.sorald;
public class C349903 {

    private C349903() {

    }

    public static char[] ArrayReversed(char[] arr) {
        char [] blubb= new char[arr.length];
        for (int i = arr.length-1; i >=0; i--) {
            blubb[i]=arr[arr.length-1-i];
        }
        return blubb;
    }

}