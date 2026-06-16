package com.sorald;
public class C220070{
public int maxMirror(int[] nums) {
 int count=0;
 int MAX=0;
  for(int i=0 ; i<nums.length ; i++)
      for(int j=nums.length-1; j>=0; j--)
         { 
          if(nums[i]==nums[j])
              { count=0;
                  for(int k=0 ; k<nums.length-i ; k++)
                  if((i+k<nums.length)&&(j-k>=0)&&(nums[i+k]==nums[j-k]))
                    count=count+1;
                   else break;
              }
            MAX=Math.max(MAX,count);  
          }

         return MAX;
}

}
