package com.sorald;


public class TwoTwo
{
    public static void main(String[] args) 
    {
    }

    public boolean twoTwo(int[] nums) 
    {
        boolean twoTwo = true;
        for (int i = 0; i < nums.length; i++)
        {   
            if (2 == nums[i])
            {
                if (i > 0 && 2 == nums[i - 1]
                 || nums.length > i+1 && 2 == nums[i+1])
                {   
                    twoTwo = true;   
                    i++;                
                } 
                else
                {
                    twoTwo = false;
                    break;
                }          
            }
        }  

        return twoTwo;
    }
}

