package com.sorald;
public class C178763{
public boolean twoTwo(int[] nums) {
    final int length = nums.length;
    for (int i = 0; i < length;){
        int count = 0;      // Used to count following 2's
        while(i < length && nums[i++] == 2){
            count++;
        }
        if(count == 1){ // No adjacent 2's! Set doesn't work.
            return false;
        }
    }
    return true; // Didn't come across a lone 2
}

}
