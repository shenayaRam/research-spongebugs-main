package com.sorald;

public class C353143 {
    private final int[] findIn;
    private int target;
    private int len;

    // Constructor with parameters
    public C353143(int[] findIn, int target, int len) {
        this.findIn = findIn;
        this.target = target;
        this.len = len;
    }

    // Method to search for a target in the array
    public static boolean search(int[] findIn, int target, int len) {
        if (len == 0)
            return false;
        if (findIn[len-1] == target)
            return true;
        return search(findIn, target, len-1);
    }
}