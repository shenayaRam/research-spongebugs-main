package com.sorald;
public class C331593{
public boolean twoTwo(int[] nums) {

  for (int i=0; i<nums.length; i++) {

    if(nums[i] == 2) {                             //If current number is 2
      if (
         // if prev or next is not 2 return true

         !(i-1>=0 && nums[i-1] == 2) &&           
         !(i+1<nums.length && nums[i+1] == 2)

         )  {   return false; }
    }
  }
  return true;
}

}
