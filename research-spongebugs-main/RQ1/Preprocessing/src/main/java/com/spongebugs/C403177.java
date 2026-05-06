package com.sorald;
public class C403177{
   public int[] post4(int[] nums) {
    int i = 0;

    int a = 0;

    for (i = 0; i < nums.length; i++) {

        if (nums[i] == 4) {
            a = i;
        }

    }

    int ab[] = new int[nums.length - a - 1];

    for (int k = 0; k < nums.length - a - 1; k++) {
        ab[k] = nums[a + k + 1];
    }

    return ab;

}

}
