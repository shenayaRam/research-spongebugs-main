package com.sorald;

public class C362585 {
    private C362585() {
        // Private constructor to hide the implicit public one.
    }

    static boolean isAscending(int[] nums) {
        for (int i = 1; i < nums.length; i++)
            if (nums[i - 1] > nums[i])
                return false;
        return true;
    }
}