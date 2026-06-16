package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C23645 {
    public static void main(String[] args) {
        List<String> months = new ArrayList<>();
        months.add("Summer");
        // <end issue>
        
        for (int i = 0; i < months.size(); i++) {
            System.out.println(months.get(i));
        }
    }
}