package com.sorald;
public class TestLoop{
public static void main(String[] args){
int currentNum = 0;
int iterator = 0;
int[] largestChain = new int[]{0,0};
for(int i = 10;i<=1000000;i++)
{
    currentNum = i;
    iterator = 0;
    System.out.println("\nCurrently Running :" + i);
    while(currentNum!=1)
    {
        iterator++;
        if(currentNum%2==0)
        {
            currentNum/=2;
        }
        else
        {
            currentNum = (currentNum*3)+1;
        }
            System.out.print(currentNum + " ");
    }
    if(iterator>largestChain[1])
    {
        largestChain[0] = i;
        largestChain[1] = iterator;
     }
  }

System.out.println("\nLargest iterator: "+largestChain[1]+" for num:"+largestChain[0]);
 }
}

