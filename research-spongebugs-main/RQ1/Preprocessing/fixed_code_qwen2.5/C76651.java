package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C76651 {
    private int[] nums; // 私有构造器隐藏隐式公共构造器。 (CODE_SMELL, major)

    public static void reassign(int[] nums) {
        // Remove this unused "A" local variable. (CODE_SMELL, minor)
        int A[] = {10, 11, 22};
        // Remove this useless assignment to local variable "A". (CODE_SMELL, major)
        A = nums;
    }
}