package com.sorald;

import java.util.Arrays;

public class C354118 {
    public static void main(String[] args) {
        String[] arr = {"hello", "world"};
        Arrays.sort(arr);
        for (String str : arr) {
            System.out.println(str);
        }
    }
}