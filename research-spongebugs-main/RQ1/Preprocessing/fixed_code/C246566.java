package com.sorald;
import java.util.HashMap;

public class C246566 {
    public static void main(String[] args) {
        HashMap<String, Integer> mapA = new HashMap<>();
        mapA.put("APPLES", 1);
        System.out.println(mapA.get("APPLES"));
        
        HashMap<String, Integer> mapB = new HashMap<>();
        mapB.put("BANANA", 2);
        System.out.println(mapB.get("BANANA"));
    }
}