package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class ArrayListTest {

    private static long outputMem(String pre, long last) {
        Runtime.getRuntime().gc();
        String pre2 = "                    " + pre;
        System.out.print(pre2.substring(pre2.length() - 20) + "  ");

        long tv = Runtime.getRuntime().freeMemory();

        System.out.print(tv);

        if (last != 0) {
            System.out.print(" " + (last - tv));
        }

        System.out.println();

        return tv;
    }

    public static void main(String[] args) {
        long lm = outputMem("Before:", 0);

        List<String> lis = new ArrayList<>();
        ((ArrayList<String>) lis).ensureCapacity(10000);

        lm = outputMem("After Aloc:", lm);

        for (int c = 0; c < 10000; c++) {
            lis.add("ABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABCABC");
        }

        lm = outputMem("After Insert:", lm);

        lis.clear();

        lm = outputMem("After Clear:", lm);

        ((ArrayList<String>) lis).trimToSize();

        outputMem("After trim:", lm);
    }
}