package com.sorald;
public class C279006{
public int maxMirror(int[] nums) {
 int maxMirror=0;

 for(int i=0;i<nums.length;i++)
 {
   int mirror=0;
   int index=lastIndexOf(nums,nums[i]);
   if(index!=-1){
    mirror++;

    for(int j=i+1;j<nums.length;j++)
    {
       if(index>=0&&existsInReverse(nums,index,nums[j]))
       {      
         mirror++;
         index--;
         continue;

        }
        else 
         break; 
    }

    if(mirror>maxMirror)
     maxMirror=mirror;
   }
 }

 return maxMirror; 
}


int lastIndexOf(int[] nums,int num){
 for(int i=nums.length-1;i>=0;i--)
 {
   if(nums[i]==num)
    return i;
 }
 return -1;
}

boolean existsInReverse(int nums[],int startIndex,int num){
  if(startIndex!=0&&(nums[startIndex-1]==num))
   return true;
  return false; 
}

}
