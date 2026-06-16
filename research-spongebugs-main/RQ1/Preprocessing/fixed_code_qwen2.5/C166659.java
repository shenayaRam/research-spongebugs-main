package com.sorald;

public class C166659 {
    // <end issue>

    public static int findMinNodes(int h) {
        return (int)(Math.round(((Math.sqrt(5)+2)/
            Math.sqrt(5))*Math.pow((1+
            Math.sqrt(5))/2,h)-1));
    }
}