package com.sorald;
public class C397474{
public int maxMirror(int[] nums) {

  // maximum mirror length found so far
  int maxlen= 0;

  // iterate through all possible mirror start indexes
  for (int front = 0; front < nums.length; front++) {

    // iterate through all possible mirror end indexes
    for (int back = nums.length - 1; back >= front; back--) {

      // this inner for-loop determines the mirror length given a fixed
      // start and end index          

      int matchlen = 0;
      Boolean match = (nums[front] == nums[back]);

      // while there is a match
      //  1. increment matchlen
      //  2. keep on checking the proceeding indexes
      while (match) {

        matchlen++;

        int front_index = front + matchlen;
        int back_index = back - matchlen;

        // A match requires
        //  1. Thee indexes are in bounds
        //  2. The values in num at the specified indexes are equal
        match =
          (front_index < nums.length) &&
          (back_index >= 0) &&
          (nums[front_index] == nums[back_index]);
      }

      // Replace the max mirror length with the new max if needed
      if (matchlen > maxlen) maxlen = matchlen;
    }
  }

  return maxlen;
}

}
