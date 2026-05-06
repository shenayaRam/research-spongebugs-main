package com.sorald;
public class C404775{
public boolean twoTwo(int[] nums) {
  boolean two = false;
  boolean result = true;

  for (int i=0; i<nums.length; i++) {
    if (nums[i] == 2) {
      if (two) {
        result = true;
      } else {
        result = false;
      }
    two = true;
    } else {
      two = false;
    }
  }

  return result;
}

}
