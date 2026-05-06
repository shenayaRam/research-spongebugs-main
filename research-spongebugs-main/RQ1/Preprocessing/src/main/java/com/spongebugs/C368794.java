package com.sorald;
public class C368794{
public boolean twoTwo(int[] nums) {
  int position = -2;
  boolean result = true;

  for (int i = 0; i < nums.length; i++) {
    if (nums[i] == 2) {
      if (position == i - 1){
        result = true;
      }
      else {
        result = false;
      }
      position = i;
    }
  }

  return result;
}

}
