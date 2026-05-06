package com.sorald;
import java.util.HashSet;
import java.util.Set;

public class Del {
    public static void main(String[] args) {
        int[] a = { 1, 3, 2, 3, 5 };
        int[] b = { 1, 3, 4, 1, 7, 3 };

        // duplicates removed by SET
        Set intersect = new HashSet();

        for (int aVal : a) {
            for (int bVal : b) {
                if (aVal == bVal) {
                    intersect.add(aVal);
                    System.out.println("->" + aVal);
                }
            }
        }
        System.out.println("Size =" + intersect.size());
    }
}

