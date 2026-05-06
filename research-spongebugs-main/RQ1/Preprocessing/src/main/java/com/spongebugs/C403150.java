package com.sorald;
public class C403150{
public boolean haveThree(int[] nums) {

    int count = 0;
    for (int i = 0; i < nums.length; i++) {

        if (nums[i] == 3) {
            if (nums.length > 1) {

                if (i == nums.length - 1 && nums[i - 1] != 3) {

                    count++;
                } else if (i < nums.length - 1 && nums[i + 1] != 3) {

                    count++;
                }

            }

        }

    }
    return count == 3;

}

}
