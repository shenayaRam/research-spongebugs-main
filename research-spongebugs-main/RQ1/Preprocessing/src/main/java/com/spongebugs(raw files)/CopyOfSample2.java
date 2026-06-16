package com.sorald;


import java.util.*;

public class CopyOfSample2 {


public static void main(String s[]){

        Set<String> set1=new HashSet<String>();
        Set<String> set2=new HashSet<String>();
        Set<String> difference=new HashSet<String>(set1);

        set1.add("1");
        set1.add("5");
        set1.add("2");

        set2.add("3");
        set2.add("2");
        set2.add("1");


        difference.removeAll(set2);
        System.out.println("Difference" +difference);
    }
}

