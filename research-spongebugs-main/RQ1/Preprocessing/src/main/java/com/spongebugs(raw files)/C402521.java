package com.sorald;
public class C402521{
public int[] m1(int[] nums) {
    int c = 0;
    for (int i = 0; i < nums.length;) {
        if(nums[i]!=4){
            i= i+1;
        }
        else if(nums[i] == 4){
             c = i;
            i = i+1;
        }
    }
    int count = 0;
    for (int i = c+1; i < nums.length; i++) {
        if(nums[i]!=4){
            count = count+1;
        }
        else 
            break;
    }
    int b[] = new int[count];
    int j = 0;
    for (int i = c+1; i < nums.length; i++) {
        b[j] = nums[i];
        j++;
    }
    return b;
}

}
