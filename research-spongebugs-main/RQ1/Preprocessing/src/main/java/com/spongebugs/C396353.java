package com.sorald;
public class C396353{
public boolean twoTwo(int[] nums) {
  for(int i = 0;i<nums.length;i++)
    if(nums[i]==2 && !isTwoBeforeOrAfter(nums,i))
      return false;
return true;
}

private boolean isTwoBeforeOrAfter(int[] nums,int i){
return i+1<nums.length && nums[i+1]==2 || i-1>=0 && nums[i-1]==2;
}

}
