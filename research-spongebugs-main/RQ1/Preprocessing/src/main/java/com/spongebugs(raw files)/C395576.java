package com.sorald;
public class C395576{
public boolean no14(int[] nums) {
  boolean isOne = false;
  boolean isFour = false;
  for(int i = 0 ; i < nums.length; i++ ) {
    if(!isOne && nums[i] == 1 ) {
       isOne = true;
    } else if(!isFour && nums[i] == 4) {
      isFour = true;
    }
  }
  return !(isOne && isFour);
}

}
