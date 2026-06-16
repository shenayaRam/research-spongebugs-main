package com.sorald;
public class C178765{
public boolean twoTwo(int[] nums) {

    if(nums.length == 1 && nums[0] == 2)
        return false;

    for(int i = 0; i < nums.length; i++) {
        if(nums[i] == 2) {
            if(i == 0) { // check the next element
                if(nums[i+1] != 2)
                    return false;
            }
            else if(i == (nums.length - 1)) { // check the previous element
                if(nums[i-1] != 2)
                    return false;
            }
            else { // check both
                if(nums[i+1] != 2 && nums[i-1] != 2)
                    return false;
            }
        }
    }

    return true;
}

}
