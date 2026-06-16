package com.sorald;

public class C242168{
    private int limit; // <end issue>

    public static int isGreater(int limit, int[] data){
        int overLimit = 0;
        for(int k = 0; k < data.length; k++){
            if (data[k] > limit) overLimit++;
        }
        return (overLimit / data.length) * 100;
    }

}