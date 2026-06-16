package com.sorald;
public class C403149{
public boolean twoTwo(int[] nums) {

    float two = 0;
    double count = 0;

    for (int i = 0; i < nums.length; i++) {

        if (i < nums.length - 2 && nums[i] == 2 && nums[i + 1] == 2 && nums[i + 2] == 2) {
            return true;
        }

        if (i < nums.length - 1 && nums[i] == 2 && nums[i + 1] == 2) {
            count++; //count the pair
        }

        if (nums[i] == 2) {
            two++;
        }
    }
    return ((count * 2) == two);
   //each pair contain 2 ,two"s .so pair*2=total two counts
   //count
}

}
