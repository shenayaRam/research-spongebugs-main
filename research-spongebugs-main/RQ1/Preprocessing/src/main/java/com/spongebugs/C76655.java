package com.sorald;
public class C76655{
static int[] nums = {0,2}; //initial value of nums

public static void reassign (int[] arr) {
    nums=arr;
}

public static void main(String[] args) {

    int[] A = {10,11,22};
    System.out.println("before reassign:"+nums[1]);
    reassign(A);
    System.out.println("after reassign:"+nums[1]);
}

}
