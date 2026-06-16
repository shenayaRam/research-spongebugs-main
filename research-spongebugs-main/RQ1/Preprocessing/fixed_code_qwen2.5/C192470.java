package com.sorald;
import java.util.HashSet;

public class C192470 {
    private String key; // I made it private on purpose

    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("a");
        set.add("b");

        for (String value : set) {
            System.out.println(value);
        }
    }
}