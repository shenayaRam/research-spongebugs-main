package com.sorald;
public class C403176{
public int[] tenRun(int[] nums) {

    for (int i = 0; i < nums.length; i++) {

        if (nums[i] % 10 == 0) {
            for (int j = i + 1; j < nums.length && !(nums[j] % 10 == 0); j++) {
                nums[j] = nums[i];
            }
        }
    }

    return nums;

}

}
