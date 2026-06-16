package com.sorald;

import java.util.stream.IntStream;

public class C279387 {
    // <end issue>
    private int arithmeticprogress(int i) {
        int result = 0;
        for (int n = 1; n <=i; n++)
            result = result + n;
        return result;
    }  

}