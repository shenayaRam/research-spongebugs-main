package com.sorald;
public class C397475{
public int maxMirror(int[] nums) {
  return maxlen_all_f(nums, 0);
}

int maxlen_all_f(int [] nums, int f) {
  return (f >= nums.length)
    ? 0
    : max(
        maxlen_for_start_f(nums, f, nums.length - 1),
        maxlen_all_f(nums, f + 1)
      );
}

int max(int a, int b){
  return (a > b)
    ? a
    : b;
}

int  maxlen_for_start_f(int [] nums, int f, int b) {
 return (b < f)
   ? 0
   : max(
       matchlen_f(nums, f, b),
       maxlen_for_start_f(nums, f, b - 1)
     );
}

int matchlen_f(int[] nums, int f, int b) {
  return match_f(nums, f, b)
    ? 1 + matchlen_f(nums, f + 1, b - 1)
    : 0;
}

Boolean match_f(int [] nums, int a, int b) {
  return (a < nums.length && b >= 0) && (nums[a] == nums[b]);
}

}
