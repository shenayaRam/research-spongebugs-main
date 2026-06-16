package com.sorald;
public class C395595{
public boolean twoTwo(int[] nums) {
  for(int i = 0 ; i < nums.length; i++ ) {
     int count = 0;
     if(nums[i] == 2 ) {

        while(i+1 < nums.length &&  nums[i+1] == 2 ) {
          count ++;
          i++;
        }

        if (count == 0 ) {
          return false;
        }
     }
  }
  return true;
}

}
