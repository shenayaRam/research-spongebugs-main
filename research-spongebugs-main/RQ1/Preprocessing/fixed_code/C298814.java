package com.sorald;

import java.util.*;

public class C298814 {
    public static String esc(int n) {
        return esc(1, n); // start at 1, go to n
    }

    // i counts from 1 to n and then stops at n
    public static String esc(int i, int n) {
        if (i == n) {
            return getDots(i - 1) + i; // base case
        }
        else {
            return getDots(i - 1) + i + "\n" + esc(i + 1, n) + "\n" + getDots(i - 1) + i;
        }
    }

    // this method just generates n number of dots for the spacing
    public static String getDots(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(".");
            sb.append(".");
// <end issue>
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(esc(5)); // call the function
    }
}