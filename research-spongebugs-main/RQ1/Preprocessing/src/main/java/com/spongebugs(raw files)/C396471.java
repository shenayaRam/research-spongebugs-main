package com.sorald;
public class C396471{
public boolean no14(int[] nums){

/*  Given an array of ints, return true if it contains no 1's OR it contains no 4's. 

    no14({1, 2, 3}) = true
    no14({1, 2, 3, 4}) = false
    no14({2, 3, 4}) = true
*/  

    boolean containsNoOnes=true, containsNoFours=true;  //We assume we don't have any 1's or 4's.
    for (int i : nums) {
        if(i==1) containsNoOnes = false;                //If we find a 1, then false.
        if(i==4) containsNoFours = false;               //If we find a 4, then false.

    }       
    return containsNoOnes || containsNoFours;           //If array did not contain any 1's return true. 
                                                        //Or if array did not contain any 4's, return true;                                                           

}

}
