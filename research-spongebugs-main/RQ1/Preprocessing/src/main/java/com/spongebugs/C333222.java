package com.sorald;
public class C333222{
 public static void main(String[] args) {
        int nums[] = { 1, 5, 3, 6, 3 };

        StringBuilder strNum = new StringBuilder(nums.length);

        for (int num : nums) {
            strNum.append(num);
        }
        int finalInt = Integer.parseInt(strNum.toString());
        System.out.println(finalInt);
    }

}
