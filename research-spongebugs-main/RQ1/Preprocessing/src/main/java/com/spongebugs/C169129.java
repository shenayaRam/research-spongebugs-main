package com.sorald;
public class C169129{
public boolean no14(int[] nums) {
    int one = 0;
    int four = 0;

    for (int i=0; i<nums.length; i++)
    {
        if (nums[i] == 1) one++;
        if (nums[i] == 4) four++;
    }

    if (one > 0 && four > 0) return false;
    else return true;
}

}
