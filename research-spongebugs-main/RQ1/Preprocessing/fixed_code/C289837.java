package com.sorald;
import java.util.*;

public class C289837 {
    public void setArray1(int[] farray) {
        int[] data1 = new int[180];
        // <end issue>
        //int[] farray = new int[180];
        data1 = Arrays.copyOf(farray, 180);
    }
}