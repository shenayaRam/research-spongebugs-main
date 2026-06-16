package com.sorald;

public class C76646 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C76646() {}

    public static void reassign(int[] nums) {
        int[] A = {10, 11, 22};
        // Remove this useless assignment to local variable "nums". (CODE_SMELL, major)
        nums = A;
    }
}