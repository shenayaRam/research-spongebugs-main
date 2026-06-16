package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C214093 {
    public static void main(String[] args) {
        Long boxed = new Long(1);
        // <end issue>

        ArrayList<Long> longList = new ArrayList<>();
        longList.add(boxed);
        longList.add(boxed); // <start issue>
        System.out.println(longList);
    }
}